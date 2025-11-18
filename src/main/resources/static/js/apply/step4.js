function applyStep4() {
    const trainerKey = document.querySelector('input[name="trainerKey"]').value;
    const url = '/ko/apply/applyStep4';

    const formData = new FormData();
    let fileAdded = false;

    // 파일 수집
    document.querySelectorAll('input[type="file"]').forEach(input => {
        const file = input.files[0];
        const category = input.getAttribute('data-category');

        if (file && file.size > 0) {
            formData.append('fileList', file);
            formData.append('fileCategory', category);
            fileAdded = true;
        }
    });

    // 삭제될 파일 ID 수집
    const deleteFileIdList = Array.from(document.querySelectorAll('input[name="deleteFileIdList"]'))
        .map(input => input.value);

    // ✅ 파일 없이 삭제만 있는 경우 → JSON 전송
    if (!fileAdded && !deleteFileIdList.length > 0) {
        alert("수정된 파일이 없습니다");
        return false;
    }

    // ✅ 파일 없이 삭제만 있는 경우 → JSON 전송
    if (!fileAdded && deleteFileIdList.length > 0) {
        const jsonData = {
            trainerKey: trainerKey,
            deleteFileIdList: deleteFileIdList
        };

        fetch(url + '/deleteOnly', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'X-CSRF-TOKEN': document.getElementById("csrf").value
            },
            body: JSON.stringify(jsonData)
        })
            .then(response => response.json())
            .then(data => {
                alert(data.message || '삭제 완료!');
            })
            .catch(error => {
                console.error('❌ applyStep4 Error:', error);
                alert(error.message || '서버 오류가 발생했습니다. 나중에 다시 시도해주세요.');
            });
        return;
    }

    // ✅ 파일 있는 경우 기존 multipart 전송
    formData.append('trainerKey', trainerKey);
    deleteFileIdList.forEach(id => {
        formData.append('deleteFileIdList', id);
    });

    fetch(url, {
        method: 'POST',
        body: formData,
        headers: {
            'X-CSRF-TOKEN': document.getElementById("csrf").value
        }
    })
        .then(response => response.json())
        .then(data => {
            alert(data.message || '저장 완료!');
        })
        .catch(error => {
            console.error('❌ applyStep4 Error:', error);
            alert(error.message || '서버 오류가 발생했습니다. 나중에 다시 시도해주세요.');
        });
}

//updateFile 삭제
function removeUploadedFileById(fileIdInputName) {
    const fileIdInput = document.querySelector(`input[name="${fileIdInputName}"]`);
    if (fileIdInput) {
        const fileId = fileIdInput.value;

        // 기존 span 감추기
        const infoSpan = fileIdInput.closest('span');
        if (infoSpan) {
            infoSpan.style.display = 'none';
        }

        // hidden input 추가 (삭제용)
        if (!document.querySelector(`input[name="deleteFileIdList"][value="${fileId}"]`)) {
            const input = document.createElement('input');
            input.type = 'hidden';
            input.name = 'deleteFileIdList';
            input.value = fileId;
            document.getElementById('fileform').appendChild(input);
        }
    }
}