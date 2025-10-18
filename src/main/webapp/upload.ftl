<html lang="en">

<#include "base.ftl">

<#macro title>
    Upload File
</#macro>

<#macro script><script></script></#macro>

<#macro content>
    <P>Upload file</p>
    <form action="/upload" method="post" enctype="multipart/form-data">
        <input type="file" name="file">
        <br>
        <input type="submit" value="upload">
    </form>
</#macro>
</html>