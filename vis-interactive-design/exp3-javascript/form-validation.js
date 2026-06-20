/**
 * form-validation.js - 表单验证与页面交互脚本
 * 实验3：JavaScript应用
 * 作者：Caspian | 华南农业大学 | 可视化交互设计课程
 *
 * 功能说明：
 * 1. 页面载入时根据当前时间弹出"早上好"/"下午好"/"晚上好"问候语
 * 2. 表单提交前进行客户端验证（非空检查）
 * 3. 验证不通过时弹出警示框并将光标定位到首个空白字段
 * 4. 验证通过后自动提交表单到project_save.jsp
 */

/* ============================================================
   一、页面加载时的时间问候功能
   ============================================================ */
window.addEventListener('DOMContentLoaded', function () {
    // 获取当前系统时间的小时数（0-23）
    var now = new Date();
    var hour = now.getHours();
    var greeting = '';

    // 根据小时判断时间段
    // 早上：5:00 - 11:59
    // 下午：12:00 - 17:59
    // 晚上：18:00 - 次日4:59
    if (hour >= 5 && hour < 12) {
        greeting = '早上好！新的一天开始了，祝您学习愉快！';
    } else if (hour >= 12 && hour < 18) {
        greeting = '下午好！请注意劳逸结合，保持高效工作状态！';
    } else {
        greeting = '晚上好！夜深了，请注意休息，保重身体！';
    }

    // 使用alert弹出问候语
    alert(greeting);

    // 同时在控制台输出当前时间信息，方便调试
    console.log('页面加载时间：' + now.toLocaleString());
    console.log('当前小时数：' + hour + '，问候语：' + greeting);
});


/* ============================================================
   二、表单非空验证功能
   ============================================================ */

/**
 * 表单验证主函数
 * 在表单提交时被调用，逐一检查必填字段是否为空
 * 若存在空字段则阻止提交并给出提示
 *
 * @returns {boolean} 验证是否通过（true=通过，false=不通过）
 */
function validateForm() {
    // 定义所有需要验证的必填字段
    // 每个字段包含：id（HTML元素的id）、name（中文名称，用于提示信息）
    var requiredFields = [
        { id: 'projectTitle',       name: '项目标题'    },
        { id: 'projectMembers',     name: '项目成员'    },
        { id: 'projectType',        name: '项目类型'    },
        { id: 'projectDuration',    name: '项目起止时间' },
        { id: 'projectDescription', name: '项目介绍'    },
        { id: 'projectTech',        name: '技术栈'      },
        { id: 'projectContribution',name: '个人贡献'    },
        { id: 'projectAchievement', name: '取得成果'    }
    ];

    // 用于记录第一个为空的字段元素（后续将光标定位到此处）
    var firstEmptyField = null;

    // 遍历所有必填字段进行非空检查
    for (var i = 0; i < requiredFields.length; i++) {
        var field = requiredFields[i];
        var element = document.getElementById(field.id);

        // 防御性检查：确保元素存在于DOM中
        if (!element) {
            console.error('表单元素未找到：#' + field.id);
            continue;
        }

        // 获取字段值并去除首尾空白字符
        // 对于select元素，检查其value属性；对于input/textarea，检查其value
        var value = element.value.trim();

        // 去除首尾空白后若为空字符串，则判定为"未填写"
        if (value === '') {
            // 记录第一个空字段（用于后续光标定位）
            if (firstEmptyField === null) {
                firstEmptyField = element;
            }

            // 为该字段添加错误样式类（红色边框提示）
            element.classList.add('error');

            // 显示该字段下方关联的错误提示文字（如果有的话）
            var errorMsg = document.getElementById(field.id + 'Error');
            if (errorMsg) {
                errorMsg.style.display = 'block';
                errorMsg.textContent = '✘ 此项不能为空，请填写' + field.name;
            }

            console.warn('验证失败：' + field.name + ' 不能为空');
        } else {
            // 字段已填写，移除可能的错误样式
            element.classList.remove('error');

            // 隐藏错误提示文字
            var errorMsg = document.getElementById(field.id + 'Error');
            if (errorMsg) {
                errorMsg.style.display = 'none';
            }
        }
    }

    // 如果存在空字段，执行以下处理
    if (firstEmptyField !== null) {
        // 弹出警示框，告知用户有必填字段未填写
        // 提示信息清晰指明明错误原因和处理方式
        alert('表单提交失败！\n\n存在必填字段未填写，请检查标红的字段并完成填写。\n页面将自动定位到第一个空字段。');

        // 将光标聚焦到第一个为空的输入控件
        // 使用setTimeout确保alert对话框关闭后再执行聚焦（部分浏览器中alert会阻塞DOM操作）
        firstEmptyField.focus();

        // 如果该字段不可见（可能被滚动条遮挡），滚动到该字段所在位置
        firstEmptyField.scrollIntoView({ behavior: 'smooth', block: 'center' });

        // 返回false阻止表单提交
        return false;
    }

    // 所有字段均通过验证
    console.log('表单验证通过，准备提交...');
    return true;
}


/* ============================================================
   三、表单提交处理
   ============================================================ */

/**
 * 表单提交事件处理函数
 * 此函数绑定到表单的onsubmit事件
 * 当用户点击提交按钮时自动触发
 *
 * @param {Event} event - 表单提交事件对象
 * @returns {boolean} 是否允许表单提交
 */
function handleFormSubmit(event) {
    // 首先执行验证
    var isValid = validateForm();

    // 如果验证不通过，阻止表单提交
    if (!isValid) {
        // 阻止表单的默认提交行为
        if (event && event.preventDefault) {
            event.preventDefault();
        }
        return false;
    }

    // 验证通过，设置表单的action和method属性
    // 根据实验PPT要求：this.form.action = "project_save.jsp"
    var form = document.getElementById('projectForm');
    form.action = 'project_save.jsp';
    form.method = 'POST';

    // 在控制台输出即将提交的数据摘要（调试用）
    console.log('表单即将提交到：' + form.action);
    console.log('提交方法：' + form.method);
    console.log('提交数据字段数：' + (form.elements.length - 2)); // 减去两个按钮元素

    // 允许表单提交（返回true）
    return true;
}


/* ============================================================
   四、输入字段的实时清除错误状态
   ============================================================ */

/**
 * 为所有必填字段绑定实时监听
 * 当用户开始在之前为空的字段中输入内容时，自动清除错误样式
 * 提升用户体验：用户修正错误后即时获得正向视觉反馈
 */
(function bindInputListeners() {
    var requiredFieldIds = [
        'projectTitle', 'projectMembers', 'projectType',
        'projectDuration', 'projectDescription', 'projectTech',
        'projectContribution', 'projectAchievement'
    ];

    // 等待DOM加载完成后再绑定事件
    window.addEventListener('DOMContentLoaded', function () {
        for (var i = 0; i < requiredFieldIds.length; i++) {
            var element = document.getElementById(requiredFieldIds[i]);
            if (element) {
                // 在input事件中检查：用户每次输入内容时（包括粘贴、删除等操作）
                element.addEventListener('input', function (e) {
                    var target = e.target;
                    // 当字段不再为空时，移除错误样式
                    if (target.value.trim() !== '') {
                        target.classList.remove('error');
                        var errorMsg = document.getElementById(target.id + 'Error');
                        if (errorMsg) {
                            errorMsg.style.display = 'none';
                        }
                    }
                });
            }
        }
    });
})();


/* ============================================================
   五、重置按钮增强处理
   ============================================================ */

/**
 * 表单重置时清除所有错误状态
 * 当用户点击重置按钮后，除了清空表单内容外，
 * 还需要清除之前验证产生的红色错误样式
 */
window.addEventListener('DOMContentLoaded', function () {
    var form = document.getElementById('projectForm');
    var resetBtn = document.getElementById('resetBtn');

    if (resetBtn && form) {
        // 监听重置按钮的点击事件
        resetBtn.addEventListener('click', function () {
            // 使用setTimeout确保在浏览器默认重置行为执行后再清除样式
            // 因为reset按钮的默认行为会清空所有输入值
            setTimeout(function () {
                // 清除所有字段的错误样式
                var errorFields = form.querySelectorAll('.error');
                for (var i = 0; i < errorFields.length; i++) {
                    errorFields[i].classList.remove('error');
                }

                // 隐藏所有错误提示消息
                var errorMessages = form.querySelectorAll('.error-message');
                for (var j = 0; j < errorMessages.length; j++) {
                    errorMessages[j].style.display = 'none';
                }

                console.log('表单已重置，所有错误状态已清除');
            }, 50);
        });
    }
});


/* ============================================================
   六、辅助调试功能（开发阶段使用，生产环境可移除）
   ============================================================ */

/**
 * 在浏览器控制台输出表单验证相关的调试信息
 * 帮助开发者了解当前表单状态
 */
window.debugForm = function () {
    var form = document.getElementById('projectForm');
    if (!form) {
        console.error('表单元素未找到');
        return;
    }

    console.group('=== 表单调试信息 ===');
    console.log('表单元素数量：', form.elements.length);
    var fields = [
        'projectTitle', 'projectMembers', 'projectType', 'projectDuration',
        'projectDescription', 'projectTech', 'projectContribution',
        'projectAchievement', 'projectUrl'
    ];
    for (var i = 0; i < fields.length; i++) {
        var el = document.getElementById(fields[i]);
        if (el) {
            var val = el.value.trim();
            console.log(
                fields[i] + ': ' +
                (val === '' ? '(空)' : val.substring(0, 30) + (val.length > 30 ? '...' : '')) +
                ' [' + (val === '' ? '❌未填' : '✅已填') + ']'
            );
        }
    }
    console.groupEnd();
};
