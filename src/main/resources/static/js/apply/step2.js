function applyStep2() {
    const eduList = collectEducationData();
    const trainerCareerList =  collectLectureData();
    const trainerEtcCareerList =  collectEtcData();
    const trainerKey = document.querySelector('input[name="trainerKey"]').value;
    const url = '/ko/apply/applyStep2';

    fetch(url, {
        method: 'POST',
        body: JSON.stringify({
            trainerKey,
            educationList: eduList,
            careerList :trainerCareerList ,
            careerEtcList :trainerEtcCareerList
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
        console.error('❌ applyStep2 Error:', error);
        alert('서버 오류가 발생했습니다. 나중에 다시 시도해주세요.');
    });
}

function collectEducationData() {
    const tables = Array.from(document.querySelectorAll('[id^="TABLE_SH_"]'))
        .filter(table => !table.id.endsWith('_no_')); // 템플릿 테이블 제외

    const dataList = [];

    tables.forEach((table) => {
        const index = table.id.split('TABLE_SH_')[1]; // 예: '1', '2'...

        const edu = {
            schoolName: document.querySelector(`#school_nm_${index}`)?.value || '',
            major: document.querySelector(`#major_${index}`)?.value || '',
            country: document.querySelector(`#country_${index}`)?.value || '',
            city: document.querySelector(`#city_${index}`)?.value || '',
            startYyyymm:
                (document.querySelector(`#start_yy_${index}`)?.value || '') +
                (document.querySelector(`#start_mm_${index}`)?.value || ''),
            endYyyymm:
                (document.querySelector(`#end_yy_${index}`)?.value || '') +
                (document.querySelector(`#end_mm_${index}`)?.value || ''),
            degree: document.querySelector(`#degree_cd_${index}`)?.value || '',
            graduatedYn: document.querySelector(`#grad_yn_${index}`)?.value || ''
        };

        dataList.push(edu);
    });

    return dataList;
}

function collectLectureData() {
    const tables = Array.from(document.querySelectorAll('[id^="TABLE_LECT_"]'))
        .filter(table => !table.id.endsWith('_no_')); // 템플릿 제외

    const dataList = [];

    tables.forEach((table) => {
        const index = table.id.split('TABLE_LECT_')[1]; // 예: '1'

        const lecture = {
            careerType: 'LECTURE',
            companyName: document.querySelector(`#c_company_nm_${index}`)?.value || '',
            location: document.querySelector(`#c_city_${index}`)?.value || '',
            languageCd: document.querySelector(`#c_subject_cd_${index}`)?.value || '',
            lectureSubject: document.querySelector(`#c_lecture_subject_${index}`)?.value || '',
            target: document.querySelector(`#c_target_cd_${index}`)?.value || '',
            salary: document.querySelector(`#c_pay_${index}`)?.value || '',
            startYyyymm:
                (document.querySelector(`#c_start_yy_${index}`)?.value || '') +
                (document.querySelector(`#c_start_mm_${index}`)?.value || ''),
            endYyyymm:
                (document.querySelector(`#c_end_yy_${index}`)?.value || '') +
                (document.querySelector(`#c_end_mm_${index}`)?.value || ''),
            resignReason: document.querySelector(`#c_reason_${index}`)?.value || ''
        };

        dataList.push(lecture);
    });

    return dataList;
}

function collectEtcData() {
    const tables = Array.from(document.querySelectorAll('[id^="TABLE_ETC_"]'))
        .filter(table => !table.id.endsWith('_no_')); // 템플릿 제외

    const dataList = [];

    tables.forEach((table) => {
        const index = table.id.split('TABLE_ETC_')[1]; // 예: '1', '2'...

        const career = {
            companyName: document.querySelector(`#c2_company_nm_${index}`)?.value || '',
            careerType:'OTHER',
            location: document.querySelector(`#c2_city_${index}`)?.value || '',
            departmentName: document.querySelector(`#c2_part_${index}`)?.value || '',
            salary: document.querySelector(`#c2_pay_${index}`)?.value || '',
            startYyyymm:
                (document.querySelector(`#c2_start_yy_${index}`)?.value || '') +
                (document.querySelector(`#c2_start_mm_${index}`)?.value || ''),
            endYyyymm:
                (document.querySelector(`#c2_end_yy_${index}`)?.value || '') +
                (document.querySelector(`#c2_end_mm_${index}`)?.value || ''),
            resignReason: document.querySelector(`#c2_reason_${index}`)?.value || ''
        };

        dataList.push(career);
    });

    return dataList;
}
