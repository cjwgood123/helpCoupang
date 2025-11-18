function applyStep5() {
    const trainerKey = document.querySelector('input[name="trainerKey"]').value;
    const url = '/ko/apply/applyStep5';

    const prefField = collectPrefFieldData();
    const workInfo = collectWorkAvailability();
    const supportInfo = collectSupportInfo();

    const supplyList = [{
        trainerKey: trainerKey,
        ...prefField,
        ...workInfo,
        ...supportInfo
    }];

    const payload = {
        trainerKey: trainerKey,
        supplyListInfo: supplyList
    };

    fetch(url, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'X-CSRF-TOKEN': document.getElementById("csrf").value
        },
        body: JSON.stringify(payload)
    })
        .then(response => response.json())
        .then(data => {
            if (!data.success) throw new Error(data.message || '오류 발생');
            alert(data.message || '저장 완료!');
        })
        .catch(error => {
            console.error('❌ applyStep5 Error:', error);
            alert(error.message || '저장 중 오류가 발생했습니다.');
        });
}

// Json Data  collect data  coolect - function
function collectWorkAvailability() {
    const workHoursCode = document.querySelector('input[name="workHoursCode"]:checked')?.value || '';
    const availableDate =
        (document.querySelector('#lect_yy')?.value || '') +
        (document.querySelector('#lect_mm')?.value || '') +
        (document.querySelector('#lect_dd')?.value || '');

    return {
        workHoursCode,
        availableDate
    };
}
function collectSupportInfo() {
    const supportedField = document.querySelector('#site_gubun')?.value || '';
    const supportPath = document.querySelector('input[name="supportPath"]')?.value || '';

    return {
        supportedField,
        supportPath
    };
}

function collectPrefFieldData() {
    const mainCategory = document.querySelector('#category_sel0')?.value || '';
    const subjectCodes = Array.from(document.querySelectorAll('input[name="subjectCodeList"]'))
        .map(input => input.value)
        .join(','); // 쉼표 구분

    const availableDate =
        (document.querySelector('#lect_yy')?.value || '') +
        (document.querySelector('#lect_mm')?.value || '') +
        (document.querySelector('#lect_dd')?.value || '');

    const workHoursCode = document.querySelector('input[name="workHoursCode"]:checked')?.value || '';
    const supportedField = document.querySelector('#site_gubun')?.value || '';
    const supportPath = document.querySelector('input[name="supportPath"]')?.value || '';

    const prefFieldData = {
        prefSeq: document.querySelector('input[name="prefSeq"]')?.value || null,
        mainCategory: mainCategory,
        subCategory: subjectCodes,
        availableDate: availableDate,
        workHoursCode: workHoursCode,
        supportedField: supportedField,
        supportPath: supportPath
    };

    return prefFieldData;
}

//지원과목  ApplyStep5  지원과목 영역 화면 제어
let categoryCount = 0;
let categoryIndex = 1;

function categoryChange() {
    const firstSelect = document.getElementById('category_sel0');
    const secondSelect = document.getElementById('category_sel1');
    const selectedCode = firstSelect.value;

    // 초기화
    secondSelect.value = "";
    secondSelect.style.display = 'none';

    const allOptions = Array.from(secondSelect.options);
    let hasMatch = false;

    allOptions.forEach(opt => {
        if (!opt.value) return; // 첫 번째 "----" 옵션은 항상 보이기

        if (opt.dataset.opt1 === selectedCode) {
            opt.style.display = '';
            hasMatch = true;
        } else {
            opt.style.display = 'none';
        }
    });

    if (hasMatch) {
        secondSelect.style.display = 'inline-block';
    }
}

function categoryAdd() {
    const select1 = document.getElementById("category_sel1");
    const selected = select1.options[select1.selectedIndex];

    const subCode = selected.value;
    const subName = selected.text;
    const parentName = selected.dataset.pname;

    if (!subCode || !parentName) return;

    if (categoryCount >= 3) {
        alert("지원과목은 최대 3개까지 선택 가능합니다.");
        select1.value = ""; // 초기화
        return;
    }

    // 중복 방지
    if (document.querySelector(`#DIV_category_list li[data-code="${subCode}"]`)) {
        alert("이미 추가된 과목입니다.");
        return;
    }

    const li = document.createElement("li");
    const id = "subject_" + categoryIndex++;

    li.id = id;
    li.setAttribute("data-code", subCode);
    li.innerHTML = `${categoryCount + 1}. [${parentName}] - ${subName}
        <a href="javascript:categoryDel('${id}')">
            <img src="/images/common/btn_del.gif" alt="삭제">
        </a>
        <input type="hidden" name="subjectCodeList" value="${subCode}"/>`;

    document.getElementById("DIV_category_list").appendChild(li);

    categoryCount++;
    select1.value = ""; // 초기화
}

//categoryAdd 내부 스크립트함수에서 작동
function categoryDel(id) {
    const li = document.getElementById(id);
    if (li) {
        li.remove();
        categoryCount--;

        // 번호 다시 부여
        const listItems = document.querySelectorAll("#DIV_category_list li");
        listItems.forEach((li, idx) => {
            const text = li.innerHTML;
            li.innerHTML = `${idx + 1}. ${text.substring(text.indexOf("[") - 1)}`;
        });
    }
}