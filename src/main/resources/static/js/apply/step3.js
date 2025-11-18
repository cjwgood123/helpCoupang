function applyStep3() {
    const trainerKey = document.querySelector('input[name="trainerKey"]').value;
    const url = '/ko/apply/applyStep3';
    const  licenseLIst  = collectLicenseData();
    const  trainerExamList  = collectLanguageTestData();
    fetch(url, {
        method: 'POST',
        body: JSON.stringify({
            licenseListVo : licenseLIst,
            trainerExamList :trainerExamList ,
            trainerKey,
        }),
        headers: {
            'Content-Type': 'application/json',
            'X-CSRF-TOKEN': document.getElementById("csrf").value
        }
    }).then(response => {
        if (!response.ok) {
            throw new Error('서버 응답 오류');
        }
        return response.json();
    }).then(data => {
        if (data.success) {
            alert(data.message || '저장 완료!');
            // moveToNextStep('2');
        } else {
            alert(data.message || '처리된 내용이 없습니다.');
        }
    }).catch(error => {
        console.error('❌ applyStep3 Error:', error);
        alert('서버 오류가 발생했습니다. 나중에 다시 시도해주세요.');
    });
}

function collectLicenseData() {
    const tables = Array.from(document.querySelectorAll('[id^="TABLE_CERT_"]'))
        .filter(table => !table.id.endsWith('_no_')); // 템플릿 제외
    const dataList = [];

    tables.forEach((table) => {
        const index = table.id.split('TABLE_CERT_')[1]; // 예: '1', '2'...

        const license = {
            certCode: document.querySelector(`#c_cert_nm_${index}`)?.value || '',
            issuingOrg: document.querySelector(`#c_org_nm_${index}`)?.value || '',
            obtainDate:
                (document.querySelector(`#c_yy_${index}`)?.value || '') +
                (document.querySelector(`#c_mm_${index}`)?.value || '') +
                (document.querySelector(`#c_dd_${index}`)?.value || '')
        };

        dataList.push(license);
    });

    return dataList;
}
function collectLanguageTestData() {
    const tables = Array.from(document.querySelectorAll('[id^="TABLE_LANG_"]'))
        .filter(table => !table.id.endsWith('_no_'));

    const dataList = [];

    tables.forEach((table) => {
        const index = table.id.split('TABLE_LANG_')[1];

        const examCode = document.querySelector(`#l_cert_nm_${index}`)?.value.trim() || '';
        const obtainDate =
            (document.querySelector(`#l_yy_${index}`)?.value.trim() || '') +
            (document.querySelector(`#l_mm_${index}`)?.value.trim() || '') +
            (document.querySelector(`#l_dd_${index}`)?.value.trim() || '');

        const scoreSelect = document.querySelector(`#l_score_cd_${index}`)?.value.trim() || '';
        const scoreInput = document.querySelector(`#l_score_etc_${index}`)?.value.trim() || '';
        let fullScore = '';
        let examExtra = '';

        // 서브 점수 조합
        if (['061001'].includes(examCode)) {
            fullScore = scoreInput;
            const lc = document.querySelector(`#l_score_etc2_${index}`)?.value.trim();
            const rc = document.querySelector(`#l_score_etc3_${index}`)?.value.trim();
            const wr = document.querySelector(`#l_score_etc4_${index}`)?.value.trim();
            const spk = document.querySelector(`#l_score_etc5_${index}`)?.value.trim();

            const subScores = [];
            if (lc) subScores.push(`LC:${lc}`);
            if (rc) subScores.push(`RC:${rc}`);
            if (wr) subScores.push(`WR:${wr}`);
            if (spk) subScores.push(`SPK:${spk}`);

            if (subScores.length > 0) {
                fullScore += (fullScore ? '|' : '') + subScores.join('|');
            }
        } else if (['061002', '061004', '061005', '061008', '061009', '061010', '061011', '061012', '061013', '061014', '061015'].includes(examCode)) {
            fullScore = scoreInput;
        } else if (examCode === '061006') {
            // IELTS: 기타 선택 시 입력값, 아니면 선택값
            fullScore = scoreSelect === '9999' ? scoreInput : scoreSelect;
        } else if (examCode === '061007') {
            // OPIc: 기타 선택 시 입력값, 아니면 선택값
            fullScore = scoreSelect === '9999' ? scoreInput : scoreSelect;
        } else if (examCode === '061016') {
            fullScore = scoreInput;
            examExtra = document.querySelector(`#l_cert_etc_${index}`)?.value.trim() || '';
        }

        // ✅ 모두 빈값이면 아예 push 하지 않음
        if (!(examCode === '' && fullScore === '' && obtainDate === '' && examExtra === '')) {
            const langTest = {
                examCode: examCode, // 기존 코드값을 EXAM_CODE에 저장
                //examCode: examCode === '061016' ? document.querySelector(`#l_cert_etc_${index}`)?.value.trim() || '' : '', // ETC인 경우에만 사용자 입력값 저장
                score: fullScore,
                obtainDate: obtainDate,
                examExtra: examExtra
            };
            dataList.push(langTest);
        }
    });

    return dataList;
}
// 공인시험 영역  외국어시험  변경  스크트 함수
function langChange(value, index, etcValue) {
    // 기타 시험명 입력창 처리
    const etcInput = document.getElementById(`l_cert_etc_${index}`);
    if (etcInput) {
        etcInput.style.display = ( value === '061016') ? 'inline-block' : 'none';
        etcInput.value = (( value === '061016') && etcValue) ? etcValue : '';
    }

    const labels = ['2', '3', '4', '5'];

    // 모든 상세 점수 칸 숨기기
    labels.forEach(num => {
        const label = document.getElementById(`l_score_etc${num}lb_${index}`);
        const input = document.getElementById(`l_score_etc${num}_${index}`);
        if (label) label.style.display = 'none';
        if (input && input.parentElement) input.parentElement.style.display = 'none';
    });

    // 시험 종류별 상세 점수 보이기
    if (['061001'].includes(value)) {
        labels.forEach(num => {
            const label = document.getElementById(`l_score_etc${num}lb_${index}`);
            const input = document.getElementById(`l_score_etc${num}_${index}`);
            if (label) label.style.display = 'table-cell';
            if (input && input.parentElement) input.parentElement.style.display = 'table-cell';
        });
    }
    // 수기 입력란
    const manualInputCodes = ['061002', '061004',  '061005', '061008', '061009', '061010', '061011', '061012', '061013','061014','061015','061016'];
    const scoreEtcInput = document.getElementById(`l_score_etc_${index}`);
    if (scoreEtcInput) {
        if (manualInputCodes.includes(value)) {
            scoreEtcInput.style.display = 'inline-block';
            // 061015 시험일 때만 placeholder 설정
            if (value === '061015') {
                scoreEtcInput.placeholder = '1급甲, 2급乙';
            } else {
                scoreEtcInput.placeholder = '';
            }
        } else {
            scoreEtcInput.style.display = 'none';
            scoreEtcInput.value = '';
            scoreEtcInput.placeholder = '';
        }
    }

    // 셀렉트 박스 (오픽, 토익SPK)
    const scoreSelect = document.getElementById(`l_score_cd_${index}`);
    if (scoreSelect) {
        const scoreOptionsMap = {
            '061007': ['AL', 'IH', '기타'],
            '061006': ['8', '7', '기타']
        };

        const useSelect = ['061006', '061007'];
        if (useSelect.includes(value)) {
            const options = scoreOptionsMap[value] || [];
            scoreSelect.innerHTML = '<option value="">----</option>';
            options.forEach(opt => {
                const optEl = document.createElement('option');
                optEl.value = opt === '기타' ? '9999' : opt;
                optEl.textContent = opt;
                scoreSelect.appendChild(optEl);
            });
            scoreSelect.style.display = 'inline-block';
            scoreSelect.disabled = false;
            
            // IELTS(061006)와 OPIc(061007)에서 기타 선택 시 점수 입력란 표시
            if (value === '061006' || value === '061007') {
                scoreSelect.addEventListener('change', function() {
                    const scoreEtcInput = document.getElementById(`l_score_etc_${index}`);
                    if (scoreEtcInput) {
                        if (this.value === '9999') {
                            scoreEtcInput.style.display = 'inline-block';
                        } else {
                            scoreEtcInput.style.display = 'none';
                            scoreEtcInput.value = '';
                        }
                    }
                });
            }
        } else {
            scoreSelect.innerHTML = '<option value="">----</option>';
            scoreSelect.style.display = 'none';
            scoreSelect.disabled = true;
        }
    }
}

function addResiRow() {
    // 현재 존재하는 row 중 가장 큰 번호를 찾아냄
    const existingRows = document.querySelectorAll("tr[id^='resi_row_']");
    let maxIndex = 0;

    existingRows.forEach(row => {
        const id = row.id;
        const parts = id.split("_");
        const index = parseInt(parts[2]);
        if (index > maxIndex) maxIndex = index;
    });

    const currentRowCount = existingRows.length;
    if (currentRowCount >= 5) {
        alert("해외 거주기간은 최대 5개까지 등록 가능합니다.");
        return;
    }

    const rowCount = maxIndex + 1; // 다음에 그려질 row 번호

    // 년도 옵션 생성 함수
    const createYearOptions = (start, end) => {
        let options = '<option value="">----</option>';
        for (let year = start; year >= end; year--) {
            options += `<option value="${year}">${year}</option>`;
        }
        return options;
    };



    // 월 옵션 생성 함수 (01~12) (
    const createMonthOptions = () => {
        let options = '<option value="">----</option>';
        for (let month = 1; month <= 12; month++) {
            const padded = month.toString().padStart(2, '0');
            options += `<option value="${padded}">${month}</option>`;
        }
        return options;
    };

    // 새로운 행 HTML 생성
    const newRow = `
<tr id="resi_row_${rowCount}">
    <th>국가</th>
    <td>
    <div style="display:flex; align-items:center; gap:2px; flex-wrap:nowrap; font-size:12px; line-height:1.2;">
        <!-- 국가 -->
        <select name="r_nation_cd_${rowCount}" id="r_nation_cd_${rowCount}" style="width:150px;">
            <option value="">----</option>
${nations.map(nation => {
        return `<option value="${nation.code}">${nation.codeNm} (${nation.code})</option>`;
    }).join('')}
        </select>
        <span>기간</span>

        <!-- 시작 연도 -->
        <div style="display: flex; align-items: center;">
            <select name="r_startyy_${rowCount}" id="r_startyy_${rowCount}" style="width:60px;">
                ${createYearOptions(2025, 1980)}
            </select>
            <span>년</span>
        </div>

        <!-- 시작 월 -->
        <div style="display: flex; align-items: center;">
            <select name="r_startmm_${rowCount}" id="r_startmm_${rowCount}" style="width:20px;">
                ${createMonthOptions()}
            </select>
            <span>월</span>
        </div>

        <span style="margin: 0 4px;">~</span>

        <!-- 종료 연도 -->
        <div style="display: flex; align-items: center;">
            <select name="r_endyy_${rowCount}" id="r_endyy_${rowCount}" style="width:60px;">
                ${createYearOptions(2025, 1980)}
            </select>
            <span>년</span>
        </div>

        <!-- 종료 월 -->
        <div style="display: flex; align-items: center;">
            <select name="r_endmm_${rowCount}" id="r_endmm_${rowCount}" style="width:20px;">
                ${createMonthOptions()}
            </select>
            <span>월</span>
        </div>

        <!-- 총 거주기간 -->
        <span style="display: flex; align-items: center; margin-left: 5px; font-size: 12px; white-space: nowrap;">
            (총
            <input type="text" name="r_resi_yy_${rowCount}" id="r_resi_yy_${rowCount}"
                   style="width: 20px; text-align: center; margin: 0 2px;" readonly />
             년
            <input type="text" name="r_resi_mm_${rowCount}" id="r_resi_mm_${rowCount}"
                   style="width: 20px; text-align: center; margin: 0 2px;" readonly />
             개월)
        </span>
    </div>
</td>

</tr>
<tr id="purpose_row_${rowCount}">
    <th class="last">목적</th>
    <td class="last">
        <input type="text" name="purpose_${rowCount}" id="purpose_${rowCount}" placeholder="수기 입력"/>
    </td>
</tr>`;

    // 새 행 추가
    const table = document.getElementById("DIV_TABLE").getElementsByTagName("tbody")[0];
    table.insertAdjacentHTML("beforeend", newRow);

    // 이벤트 리스너 추가
    addEventListeners(rowCount);
}

function deleteResiRow() {
    const resiRows = document.querySelectorAll("tr[id^='resi_row_']");
    if (resiRows.length <= 1) return; // 최소 1개는 유지

    let maxIndex = 0;

    // resi_row 중 가장 큰 index 찾기
    resiRows.forEach(row => {
        const index = parseInt(row.id.replace("resi_row_", ""));
        if (!isNaN(index) && index > maxIndex) {
            maxIndex = index;
        }
    });

    const resiRow = document.getElementById(`resi_row_${maxIndex}`);
    const purposeRow = document.getElementById(`purpose_row_${maxIndex}`);

    if (resiRow) resiRow.remove();
    if (purposeRow) purposeRow.remove();
}