<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>项目提交成功 - Caspian</title>
    <!-- 引入外部CSS样式表保持视觉统一 -->
    <link rel="stylesheet" type="text/css" href="styles.css">
    <style>
        .success-icon {
            font-size: 64px;
            color: #27ae60;
            text-align: center;
            margin: 20px 0;
        }
        .result-table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
        }
        .result-table td {
            padding: 10px 15px;
            border: 1px solid #d5dbdb;
            vertical-align: top;
        }
        .result-table .rlabel {
            background-color: #f0f2f5;
            font-weight: bold;
            color: #2c3e50;
            width: 120px;
            text-align: right;
            white-space: nowrap;
        }
        .result-table .rvalue {
            color: #333;
        }
    </style>
</head>
<body>

<table class="main-table" border="0" cellpadding="0" cellspacing="0">

    <!-- 顶部横幅 -->
    <tr>
        <td class="banner">
            <h1>项目提交结果</h1>
            <h3>华南农业大学 信息与计算科学专业 | 可视化交互设计课程</h3>
        </td>
    </tr>

    <!-- 导航栏 -->
    <tr>
        <td class="navbar">
            <a href="index.html">← 返回简历首页</a>
            <a href="projects.html">← 返回项目登记表</a>
        </td>
    </tr>

    <!-- 主体内容 -->
    <tr>
        <td class="content-area">

            <div class="section">
                <div class="success-icon">✓</div>
                <h2 style="text-align:center; border:none; color:#27ae60;">
                    项目信息提交成功！
                </h2>
                <p style="text-align:center; color:#7f8c8d;">
                    以下为您刚刚提交的项目信息摘要（由JSP服务器端处理并返回）
                </p>
            </div>

            <div class="section">
                <h2>提交信息详情</h2>
                <%
                    // 设置请求编码，确保中文数据正确接收
                    request.setCharacterEncoding("UTF-8");

                    // 从请求中获取表单提交的各字段数据
                    String projectTitle = request.getParameter("projectTitle");
                    String projectMembers = request.getParameter("projectMembers");
                    String projectType = request.getParameter("projectType");
                    String projectDuration = request.getParameter("projectDuration");
                    String projectDescription = request.getParameter("projectDescription");
                    String projectTech = request.getParameter("projectTech");
                    String projectContribution = request.getParameter("projectContribution");
                    String projectAchievement = request.getParameter("projectAchievement");
                    String projectUrl = request.getParameter("projectUrl");

                    // 对null值进行处理，避免页面显示"null"字符串
                    projectTitle = (projectTitle != null) ? projectTitle : "";
                    projectMembers = (projectMembers != null) ? projectMembers : "";
                    projectType = (projectType != null) ? projectType : "";
                    projectDuration = (projectDuration != null) ? projectDuration : "";
                    projectDescription = (projectDescription != null) ? projectDescription : "";
                    projectTech = (projectTech != null) ? projectTech : "";
                    projectContribution = (projectContribution != null) ? projectContribution : "";
                    projectAchievement = (projectAchievement != null) ? projectAchievement : "";
                    projectUrl = (projectUrl != null && !projectUrl.isEmpty()) ? projectUrl : "（未提供）";

                    // 项目类型中文映射
                    String typeCN = projectType;
                    if ("web-fullstack".equals(projectType)) typeCN = "Web全栈开发";
                    else if ("web-frontend".equals(projectType)) typeCN = "Web前端开发";
                    else if ("web-backend".equals(projectType)) typeCN = "Web后端开发";
                    else if ("mobile-app".equals(projectType)) typeCN = "移动App开发";
                    else if ("miniapp".equals(projectType)) typeCN = "微信小程序开发";
                    else if ("data-analysis".equals(projectType)) typeCN = "数据分析与可视化";
                    else if ("ai-ml".equals(projectType)) typeCN = "人工智能/机器学习";
                    else if ("embedded".equals(projectType)) typeCN = "嵌入式/物联网";
                    else if ("other".equals(projectType)) typeCN = "其他类型";
                %>

                <table class="result-table">
                    <tr>
                        <td class="rlabel">项目标题：</td>
                        <td class="rvalue"><strong><%= projectTitle %></strong></td>
                    </tr>
                    <tr>
                        <td class="rlabel">项目成员：</td>
                        <td class="rvalue"><%= projectMembers %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">项目类型：</td>
                        <td class="rvalue"><%= typeCN %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">起止时间：</td>
                        <td class="rvalue"><%= projectDuration %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">技术栈：</td>
                        <td class="rvalue"><%= projectTech %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">项目介绍：</td>
                        <td class="rvalue"><%= projectDescription.replaceAll("\n", "<br>") %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">个人贡献：</td>
                        <td class="rvalue"><%= projectContribution.replaceAll("\n", "<br>") %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">取得成果：</td>
                        <td class="rvalue"><%= projectAchievement.replaceAll("\n", "<br>") %></td>
                    </tr>
                    <tr>
                        <td class="rlabel">项目链接：</td>
                        <td class="rvalue">
                            <% if (!projectUrl.equals("（未提供）")) { %>
                                <a href="<%= projectUrl %>" target="_blank"><%= projectUrl %></a>
                            <% } else { %>
                                <%= projectUrl %>
                            <% } %>
                        </td>
                    </tr>
                </table>

                <p style="text-align:center; margin-top:20px; color:#7f8c8d;">
                    <small>提交时间：<%= new java.text.SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(new java.util.Date()) %></small>
                </p>
            </div>

            <div class="section">
                <h2>后续操作</h2>
                <p style="text-align:center;">
                    <a href="projects.html" class="btn btn-submit" style="text-decoration:none; display:inline-block; margin-right:15px;">
                        继续添加新项目
                    </a>
                    <a href="index.html" class="btn btn-reset" style="text-decoration:none; display:inline-block;">
                        返回个人首页
                    </a>
                </p>
            </div>

        </td>
    </tr>

    <!-- 页脚 -->
    <tr>
        <td class="footer">
            <p>© 2025 Caspian | 华南农业大学 数学与信息学院（软件学院） 信息与计算科学专业</p>
            <p>本页面由JSP动态生成 | <a href="projects.html">返回表单</a> | <a href="#">可视化交互设计</a>课程实验3</p>
        </td>
    </tr>

</table>

</body>
</html>
