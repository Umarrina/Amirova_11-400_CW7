<html lang="en">
<#include "base.ftl">

<#macro title>Registration page</#macro>

<#macro script>
    <script>
        function checkLogin() {
            var login = document.querySelector('input[name="login"]').value;

            var xhr = new XMLHttpRequest();
            xhr.open('GET', '/checkLogin?login=' + login);
            xhr.onload = function() {
                var status = document.getElementById('login-status');
                if (xhr.responseText === 'exist') {
                    status.innerHTML = 'Логин занят';
                    status.style.color = 'red';
                } else {
                    status.innerHTML = 'Логин свободен';
                    status.style.color = 'green';
                }
            };
            xhr.send();
        }

        function checkPhoto(input) {
            var file = input.files[0];
            var errorSpan = document.getElementById('file-error');

            if (file) {
                var allowedTypes = ['image/jpeg', 'image/png', 'image/gif'];

                if (!allowedTypes.includes(file.type)) {
                    errorSpan.innerHTML = 'Неверный тип файла. Разрешены: JPG, PNG, GIF';
                    errorSpan.style.color = 'red';
                } else {
                    errorSpan.innerHTML = 'Файл принят';
                    errorSpan.style.color = 'green';
                }

                if (file.size > 5 * 1024 * 1024) {
                    errorSpan.innerHTML = 'Файл слишком большой (макс. 5MB)';
                    errorSpan.style.color = 'red';
                }
            } else {
                errorSpan.innerHTML = '';
            }
        }
    </script>
</#macro>

<#macro content>
    <form method="post" action="/sign_up" enctype="multipart/form-data">
        Login:
        <input type="text" name="login" placeholder="type your login here" oninput="checkLogin()">
        <span id="login-status" style="margin-left: 10px; font-weight: bold;"></span>
        <br>
        Password:
        <input type="password" name="password">
        <br>
        <br>
        Name:
        <input type="text" name="name" placeholder="type your name here">
        Lastname:
        <input type="text" name="lastName">
        <br>

        <P>Upload file</p>
        <input type="file" name="file" onchange="checkPhoto(this)" accept="image/jpeg,image/png,image/gif,image/webp">
        <span id="file-error" style="margin-left: 10px; font-weight: bold; color: red;">
            <#if fileError??>${fileError}</#if>
        </span>
        <br>
        <br>
        <input type="submit" value="login">
    </form>

</#macro>
</html>