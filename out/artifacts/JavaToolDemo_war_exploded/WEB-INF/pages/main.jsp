<%@ page language="java" import="java.util.*" contentType="text/html; charset=utf-8"%>
<!DOCTYPE html>
<html>

<head>
	<meta charset="utf-8">
	<meta http-equiv="X-UA-Compatible" content="IE=edge">
	<title>Java工具实例</title>
	<meta name="viewport" content="initial-scale=1, maximum-scale=1">
	<meta name="mobile-web-app-capable" content="yes">
	<meta name="mobile-web-app-status-bar-style" content="black">
	<style type="text/css">
		body {
		    width: 100vw;
		    height: 100vh;
		    overflow: hidden;
		    margin:0;
		}
		iframe {
			width: 100%;
			height:100%;
			background: white;
			border: 0;
		}
	</style>
	
</head>
<body>
	<div id="access-token-banner" style="
		position: fixed;
		top: 20px;
		right: 40px;
		z-index: 9999;
		background: #fffbe6;
		color: #d4380d;
		font-size: 18px;
		font-weight: bold;
		border: 2px solid #faad14;
		border-radius: 8px;
		padding: 10px 24px;
		box-shadow: 0 2px 8px rgba(0,0,0,0.15);
	">
		<span id="access-token-label"></span><span id="access-token-value"></span>
	</div>
	<iframe id="iframe" src=""></iframe>	

</body>
<script type="text/javascript">
	/* var iframe = document.getElementById("iframe");
	var params = '&actionUrl=${actionUrl}' +
				'&runToolUrl=${runToolUrl}' +
				'&forwardUrl=${forwardUrl}' +
				'&resourceUrl=${resourceUrl}' +
				'&coreUrl=${openInterfaceUrl}' +
				'&param=${param}'
				
	iframe.src = 'http://127.0.0.1:8000?userID=${userID}' +
						'&accessToken=${accessToken}' +
						'&bandID=${bandID}' +
						'&clientType=${clientType}' +
						'&toolID=${toolID}' +
						'&aid=21419389378723787447' + encodeURIComponent(params); */
	window.g_actToolUrl = '${actionUrl}'; // 数据接口
	window.g_runToolUrl = '${runToolUrl}'; // 工具调用
	window.g_forwardUrl = '${forwardUrl}'; // 跳转接口
	window.g_resourceUrl = '${resourceUrl}'; // 静态资源
	window.g_userId = '${userID}'; // 当前用户账号
	window.g_userName = '${userName}'
	window.g_accessToken = '${accessToken}'; // 当前用户的accessToken
	window.g_bandId = '${bandID}'; // 当前运行的帮区ID
	window.g_param = '${param}'; // 工具运行参数
	window.g_clientType = '${clientType}'; // 工具当前的运行平台
	window.g_toolId = '${toolID}'; // 工具的ID
    window.g_coreUrl = '${openInterfaceUrl}'; //开放接口
	window.g_bandObjId = '${bandObjID}'; //开放接口
	window.g_bandName = '${bandName}';
	window.g_aid = '21419389378723787447';
    //加载iframe
    var iframe = document.getElementById("iframe");
    iframe.src = "http://localhost:8000";
    if (iframe.attachEvent){
        iframe.attachEvent("onload", function(){
        	postData();
        });
    } else {
        iframe.onload = function(){
        	postData();
        };
    }
    function postData(){
        document.getElementById("iframe").contentWindow.postMessage({
        	"actionUrl":window.g_actToolUrl,
        	"runToolUrl":window.g_runToolUrl,
        	"forwardUrl":window.g_forwardUrl,
        	"resourceUrl":window.g_resourceUrl,
        	"userID":window.g_userId,
			"userName":window.g_userName,
        	"accessToken":window.g_accessToken,
        	"bandID":window.g_bandId,
        	"param":window.g_param,
        	"clientType":window.g_clientType,
        	"toolID":window.g_toolId,
        	"coreUrl":window.g_coreUrl,
			"bandObjId":window.g_bandObjId,
			"bandName":window.g_bandName,
        	"aid":window.g_aid,
        },"*")
    }
    // 显示 accessToken
    var token = window.g_accessToken || '';
    var label = 'AccessToken: ';
    if (/^\d{7}$/.test(token)) {
        label = '教师端：';
    } else if (/^\d{12}$/.test(token)) {
        label = '学生端：';
    } else if (typeof token === 'string' && token.toLowerCase() === 'root') {
        label = '管理员端：';
    }
    document.getElementById('access-token-label').innerText = label;
    document.getElementById('access-token-value').innerText = token || '无';
</script>
</html>
