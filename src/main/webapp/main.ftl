<html lang="en">
<#include "base.ftl">

<#macro title>Main Page</#macro>

<#macro script><script></script></#macro>

<#macro content>

    <h3>
        Hello, ${sessionUser!}!
        <br>
        Session ID = ${sessionId!}
        <br>
        Cookie user = ${sessionCookie!}
        <br>
        ProfilePhoto:
        <br>
    </h3>

    <h1>
        <#if image??>
            <img src="${image}" alt="Profile Photo" style="max-width: 300px;">
        </#if>
    </h1>

    <div id="my_body" class="block">
        <p>
            This is example paragraph.
            Anything in the <strong>body</strong> tag will apeear on the page.
        </p>
    </div>

</#macro>

</html>