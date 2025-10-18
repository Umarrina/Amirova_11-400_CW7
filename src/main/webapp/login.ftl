<html lang="en">
<#include "base.ftl">

<#macro title>Title</#macro>

<#macro script><script></script></#macro>

<#macro content>
    <form method="post" action="/login">
        Login:
        <input type="text" name="login" placeholder="type ypur login here">
        Password:
        <input type="password" name="password">
        <br>
        <input type="submit" value="login">

    </form>

    <h3>
        ${error!}
    </h3>

    <div id="header">
        <a href="/sign_up">Зарегистрироваться</a>
    </div>
</#macro>
</html>