function applyStep1() {
    const applyForm = document.getElementById('form01');
    const formData = new FormData(applyForm);

    //개인정보_ 강의영상URL  설정
    document.querySelectorAll('input[name^="video_url"]').forEach((input, index) => {
        if (input.value.trim() !== '') {
            formData.append(`videoUrl[${index}].videoUrl`, input.value);
            formData.append(`videoUrl[${index}].videoDesc`, ""); // 추가 필드 초기화
        }
    });

    //해외거주기간 값 설정
    document.querySelectorAll('[id^="resi_row_"]').forEach((row, index) => {
        const countryCd = row.querySelector(`[name^="r_nation_cd_"]`).value;
        const startYear = row.querySelector(`[name^="r_startyy_"]`).value;
        const startMonth = row.querySelector(`[name^="r_startmm_"]`).value.padStart(2, '0');
        const endYear = row.querySelector(`[name^="r_endyy_"]`).value;
        const endMonth = row.querySelector(`[name^="r_endmm_"]`).value.padStart(2, '0');

        const startYyyymm = startYear + startMonth;
        const endYyyymm = endYear + endMonth;

        const purposeRow = document.getElementById(`purpose_row_${index + 1}`);
        const purpose = purposeRow ? purposeRow.querySelector(`[name^="purpose_"]`).value : '';

        if (countryCd) {
            formData.append(`overResvo[${index}].countryCd`, countryCd);
            formData.append(`overResvo[${index}].purpose`, purpose);
            formData.append(`overResvo[${index}].startYyyymm`, startYyyymm);
            formData.append(`overResvo[${index}].endYyyymm`, endYyyymm);
        }
    });

    // VISA 만료일 값 설정
    const visaExyy = document.getElementById('visa_exyy').value; // 연도
    const visaExmm = document.getElementById('visa_exmm').value.padStart(2, '0'); // 월 (2자리로 패딩)
    const visaExdd = document.getElementById('visa_exdd').value.padStart(2, '0'); // 일 (2자리로 패딩)

    if (visaExyy && visaExmm && visaExdd) {
        const visaExpiryDt = visaExyy + visaExmm + visaExdd; // YYYYMMDD 형식으로 조합
        formData.append('visaExpiryDt', visaExpiryDt); // FormData에 추가
    }


    // 군 복무 시작일 처리 v _  날짜  처리 중복 너무 많으니 function 하나 생성 해야됨
    const armySyy = document.getElementById('army_syy').value;
    const armySmm = document.getElementById('army_smm').value;
    // 군 복무 종료일 처리
    const armyEyy = document.getElementById('army_eyy').value;
    const armyEmm = document.getElementById('army_emm').value;

    if (armySyy && armySmm) {
        const militaryStart = armySyy + (armySmm.padStart(2, '0')); // YYYYMM 형식으로 조합
        formData.append('militaryStart', militaryStart);
    }

    if (armyEyy && armyEmm) {
        const militaryEnd = armyEyy + (armyEmm.padStart(2, '0')); // YYYYMM 형식으로 조합
        formData.append('militaryEnd', militaryEnd);
    }


    fetch('/ko/apply/applyStep1', {
        method: 'POST',
        body : formData,
        headers: {
            'X-CSRF-TOKEN': document.getElementById("csrf").value
        }
    }).then(response => {
        if (!response.ok) {
            throw new Error('서버 응답 오류');
        }
        return response.json();
    }).then(data => {
        if (data.success) {
            // 성공 시 팝업 띄우기
            alert(data.message);  // "임시저장 완료" 메시지 표시
            //moveToNextStep('1');
        } else {
            alert(data.message);  // "처리된 내용이 없습니다." 또는 다른 오류 메시지 표시
        }
    }).catch(error => {
        console.error('Error:', error);
        alert('서버 오류가 발생했습니다. 나중에 다시 시도해주세요.');
    });

}
//applyStep1 이미지 function
function handleFileUpload(event) {
    event.stopPropagation(); // bubbling 방지
    event.preventDefault();  // form submit 방지

    const file = event.target.files[0];
    if (!file) return;

    const reader = new FileReader();
    reader.onload = function (e) {
        const img = document.getElementById('uploadedImage');
        img.src = e.target.result;
        img.style.display = 'block';

        const deleteBtn = document.getElementById('deleteButton');
        deleteBtn.style.display = 'inline-block';
    };
    reader.readAsDataURL(file);
}

function deleteImage() {
    document.getElementById('uploadedImage').src = '/static/images/apply/apply_user.gif';
    document.getElementById('imageUpload').value = '';
    document.getElementById('deleteButton').style.display = 'none';
}

document.addEventListener('DOMContentLoaded', function () {
    const maxUrls = 3;
    const videoUrlContainer = document.getElementById('videoUrlContainer');
    const addUrlButton = document.getElementById('addUrlButton');

    // ✅ url-input 요소 수를 기준으로 현재 개수 파악
    let urlCount = document.querySelectorAll('.url-input').length;

    // ✅ 아무것도 없는 경우 기본 1개 입력 필드 추가
    if (urlCount === 0) {
        addUrlField();
    }

    // ✅ 기존 삭제 버튼들 바인딩
    bindRemoveButtons();

    // ✅ 추가 버튼 클릭 이벤트
    addUrlButton.addEventListener('click', function (event) {
        event.preventDefault();
        if (urlCount < maxUrls) {
            addUrlField();
        }
    });

    // ✅ 입력 필드 하나 생성하는 함수
    function addUrlField() {
        urlCount++;

        const newDiv = document.createElement('div');
        newDiv.classList.add('url-input');

        const newInput = document.createElement('input');
        newInput.type = 'text';
        newInput.name = `video_url${urlCount}`;
        newInput.placeholder = 'https://';

        const removeButton = document.createElement('a');
        removeButton.href = '#';
        removeButton.classList.add('removeUrlButton');
        removeButton.innerHTML = '<img src="/images/common/btn_dei.gif" alt="삭제">';
        removeButton.addEventListener('click', function (event) {
            event.preventDefault();
            newDiv.remove();
            urlCount--;
            if (urlCount < maxUrls) {
                addUrlButton.style.display = 'inline';
            }
        });

        // 첫 번째 필드는 삭제 버튼 숨기기
        if (urlCount === 1) {
            removeButton.style.display = 'none';
        }

        newDiv.appendChild(newInput);
        newDiv.appendChild(removeButton);
        videoUrlContainer.appendChild(newDiv);

        if (urlCount === maxUrls) {
            addUrlButton.style.display = 'none';
        }
    }

    // ✅ 기존 삭제 버튼에 바인딩
    function bindRemoveButtons() {
        document.querySelectorAll('.removeUrlButton').forEach(button => {
            button.addEventListener('click', function (event) {
                event.preventDefault();
                this.parentElement.remove();
                urlCount--;
                if (urlCount < maxUrls) {
                    addUrlButton.style.display = 'inline';
                }
            });
        });
    }
});