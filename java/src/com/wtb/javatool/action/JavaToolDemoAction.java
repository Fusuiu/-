package com.wtb.javatool.action;

import com.fy.wetoband.tool.Tool;
import com.fy.wetoband.utils.RequestUtil;
import com.wtb.javatool.common.Result;
import com.wtb.javatool.entity.Dish;
import com.wtb.javatool.service.IDishService;
import com.wtb.javatool.vo.DishDto;
import com.wtb.javatool.entity.Teacher_request;

import com.wtb.javatool.service.IDatabaseApplicationService;
import com.wtb.javatool.entity.PublicDbApply;
import com.wtb.javatool.entity.DatabaseApplication;
import com.wtb.javatool.service.IPublicDbApplyService;
import com.wtb.javatool.service.IFileResourceService;
import com.wtb.javatool.entity.FileResource;
import io.swagger.annotations.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.HashMap;
import java.util.Map;
import java.util.Enumeration;
import java.io.BufferedReader;
import java.io.InputStreamReader;

import static org.springframework.beans.factory.config.ConfigurableBeanFactory.SCOPE_PROTOTYPE;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import com.wtb.javatool.service.ITeacherDatabaseApplicationService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.fy.wetoband.tool.Tool;
import com.wtb.javatool.entity.DbDatabase;
import com.wtb.javatool.entity.DatabaseApplyInfo;
import com.wtb.javatool.entity.PublicDatabaseCheckApply;
import com.wtb.javatool.service.DatabaseApplyInfoService;
import com.wtb.javatool.service.DbDatabaseService;
import com.wtb.javatool.service.PublicDatabaseCheckApplyService;
import io.swagger.annotations.*;
import org.apache.http.HttpRequest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

import com.wtb.javatool.entity.UserPassword;
import com.wtb.javatool.dao.UserPasswordMapper;

@RestController
@Api(value = "javatool", description = "java工具示例")
@Scope(SCOPE_PROTOTYPE) //务必使用多实例模式
@ComponentScan("com.wtb.javatool")
public class JavaToolDemoAction extends Tool {

    @Autowired
    private IDishService dishService;
    
    @Autowired
    private IDatabaseApplicationService databaseApplicationService;
    @Autowired
    private IPublicDbApplyService publicDbApplyService;
    @Autowired
    private ITeacherDatabaseApplicationService teacherDatabaseApplicationService;
    @Autowired
    private IFileResourceService fileResourceService;
    @Resource
    private DatabaseApplyInfoService databaseApplyInfoService;

    @Resource
    private PublicDatabaseCheckApplyService publicDatabaseCheckApplyService;

    @Resource
    private DbDatabaseService dbDatabaseService;

    @Resource
    private UserPasswordMapper userPasswordMapper;

   

    /**
     * 获取所有数据库申请信息
     */
    @Action
    public List<DatabaseApplyInfo> list(HttpServletRequest request, HttpServletResponse response) {
        return databaseApplyInfoService.getAllApplyInfo();
    }

    /**
     * 授权通过
     */
    @Action
    public boolean approve(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return databaseApplyInfoService.approve(id);
    }

    /**
     * 授权拒绝
     */
    @Action
    public boolean reject(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return databaseApplyInfoService.reject(id);
    }

    /**
     * 撤销授权
     */
    @Action
    public boolean revokeAuthorization(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return databaseApplyInfoService.revokeAuthorization(id);
    }

    /**
     * 获取所有公共数据库查看申请信息
     */
    @Action
    public List<PublicDatabaseCheckApply> listCheckApply(HttpServletRequest request, HttpServletResponse response) {
        return publicDatabaseCheckApplyService.getAllCheckApplyInfo();
    }

    /**
     * 公共数据库查看申请授权通过
     */
    @Action
    public boolean approveCheckApply(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return publicDatabaseCheckApplyService.approveCheckApply(id);
    }

    /**
     * 公共数据库查看申请授权拒绝
     */
    @Action
    public boolean rejectCheckApply(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return publicDatabaseCheckApplyService.rejectCheckApply(id);
    }

    /**
     * 公共数据库查看申请撤销授权
     */
    @Action
    public boolean revokeCheckApplyAuthorization(HttpServletRequest request, HttpServletResponse response) {
        Long id = Long.valueOf(request.getParameter("id"));
        return publicDatabaseCheckApplyService.revokeCheckApplyAuthorization(id);
    }

    /**
     * 获取所有 db_database 表中的数据
     */
    @Action
    public List<DbDatabase> getAllDbDatabaseInfo(HttpServletRequest request, HttpServletResponse response) {
        return dbDatabaseService.getAllDbDatabaseInfo();
    }

    @Action
    @ApiOperation(value = "添加菜品", httpMethod = "POST", notes = "添加菜品信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "name", dataType = "string", value = "菜品名称", required = true),
            @ApiImplicitParam(name = "price", dataType = "string", value = "菜品价格", required = true, defaultValue = "1"),
            @ApiImplicitParam(name = "desc", dataType = "string", value = "菜品描述", required = false)
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "添加菜品成功", response = Result.class)
    })
    public Result<String> saveDish(HttpServletRequest request, HttpServletResponse response) {

        String name = RequestUtil.getStringParameter(request, "name");
        String price = RequestUtil.getStringParameter(request, "price");
        String desc = RequestUtil.getStringParameter(request, "desc");

        Dish dish = new Dish(name, new BigDecimal(price), desc);

        final Integer save = dishService.save(dish);
        if(save <= 0){
            return Result.error("添加菜品失败");
        }

        return Result.success("添加菜品成功");
    }

    @Action
    public Result<String> helloworld(HttpServletRequest request, HttpServletResponse response) {
        return Result.success("广州城市理工你好");
    }

    @Action
    @ApiOperation(value = "修改菜品", httpMethod = "POST", notes = "修改菜品信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "name", dataType = "string", value = "菜品ID", required = true),
            @ApiImplicitParam(name = "name", dataType = "string", value = "菜品名称", required = true),
            @ApiImplicitParam(name = "price", dataType = "string", value = "菜品价格", required = true, defaultValue = "1"),
            @ApiImplicitParam(name = "desc", dataType = "string", value = "菜品描述", required = false)
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "修改菜品成功", response = Result.class)
    })
    public Result<String> updateDish(HttpServletRequest request, HttpServletResponse response) {

        Long dishId = RequestUtil.getLongParameter(request, "dishId");
        String name = RequestUtil.getStringParameter(request, "name");
        String price = RequestUtil.getStringParameter(request, "price");
        String desc = RequestUtil.getStringParameter(request, "desc");

        Dish dish = new Dish(name, new BigDecimal(price), desc);
        dish.setId(dishId);

        final Integer update = dishService.update(dish);
        if (update<=0){
            return Result.error("修改菜品失败");
        }
        return Result.success("修改菜品成功");
    }


    @Action
    @ApiOperation(value = "列出所有菜品", httpMethod = "GET", notes = "列出所有菜品")
    @ApiResponses({
            @ApiResponse(code = 200, message = "成功", response = Result.class)
    })
    @RequestMapping(value = "/listAll", method = RequestMethod.GET)
    public Result<List<DishDto>> listAll(HttpServletRequest request, HttpServletResponse response) {
        List<Dish> dishes = dishService.listAll();
        if(dishes == null || dishes.size() == 0){
            return Result.success(null);
        }

        List<DishDto> list = dishes.stream().map(new Function<Dish, DishDto>() {
            @Override
            public DishDto apply(Dish dish) {
                DishDto dto = new DishDto();
                BeanUtils.copyProperties(dish, dto);
                return dto;
            }
        }).collect(Collectors.toList());
        return Result.success(list);
    }

    @Action
    @ApiOperation(value = "删除菜品", httpMethod = "POST", notes = "删除菜品信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", dataType = "long", value = "菜品ID", required = true),
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "添加菜品成功", response = Result.class)
    })
    public Result<String> deleteDish(HttpServletRequest request, HttpServletResponse response) {

        Long dishId = RequestUtil.getLongParameter(request, "dishId");

        final Integer delete = dishService.delete(dishId);
        if (delete<=0){
            return Result.error("删除菜品失败");
        }
        return Result.success("删除菜品成功");
    }

    @Action
    @ApiOperation(value = "测试数据库连接", httpMethod = "GET", notes = "验证数据库是否连接正常")
    @ApiResponses({
            @ApiResponse(code = 200, message = "成功", response = Result.class)
    })
    @RequestMapping("/testDbConnection")
    public Result<String> testDbConnection(HttpServletRequest request, HttpServletResponse response) {
        try {
            // 尝试获取所有菜品，如果能执行不抛异常就说明连接正常
            List<Dish> dishes = dishService.listAll();
            return Result.success("数据库连接正常");
        } catch (Exception e) {
            return Result.error("数据库连接异常: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/listPublicDbApplies", method = RequestMethod.GET)
    public Result<List<PublicDbApply>> listPublicDbApplies(HttpServletRequest request, HttpServletResponse response) {
        List<PublicDbApply> applies = publicDbApplyService.listAll();
        if (applies == null || applies.isEmpty()) {
            return Result.success(null);
        }
        return Result.success(applies);
    }

    @Action
    @ApiOperation(value = "列出所有学生数据库申请", httpMethod = "GET", notes = "列出所有学生数据库申请")
    @ApiResponses({
            @ApiResponse(code = 200, message = "成功", response = Result.class)
    })
    @RequestMapping(value = "/listStudentApplications", method = RequestMethod.GET)
    public Result<List<DatabaseApplication>> listStudentApplications(HttpServletRequest request, HttpServletResponse response) {
        List<DatabaseApplication> list = databaseApplicationService.listAll();
        if (list == null || list.isEmpty()) {
            return Result.success(null);
        }
        return Result.success(list);
    }

    @Action
    @ApiOperation(value = "授权学生数据库申请", httpMethod = "POST", notes = "对学生数据库申请进行授权")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", dataType = "int", value = "申请ID", required = true),
            @ApiImplicitParam(name = "status", dataType = "string", value = "授权状态", required = true, defaultValue = "未审核")
    })
    @ApiResponses({
            @ApiResponse(code = 200, message = "授权成功", response = Result.class)
    })
    @RequestMapping(value = "/authorizeStudentApplication", method = RequestMethod.POST)
    public Result<String> authorizeStudentApplication(HttpServletRequest request, HttpServletResponse response) {
        Integer id = Integer.valueOf(RequestUtil.getStringParameter(request, "id"));
        String status = RequestUtil.getStringParameter(request, "status"); // 这里会收到"未审核"
        int result = databaseApplicationService.authorize(id, status);
        if (result > 0) {
            return Result.success("授权成功");
        } else {
            return Result.error("授权失败");
        }
    }

    @Action
    @RequestMapping(value = "/submitPublicDbCheckApply", method = RequestMethod.POST)
    public Result<String> submitPublicDbCheckApply(HttpServletRequest request, HttpServletResponse response) {
        String reason = RequestUtil.getStringParameter(request, "reason");
        String applyTablename = RequestUtil.getStringParameter(request, "apply_tablename");
        String status = RequestUtil.getStringParameter(request, "status");
        if (status == null) status = "未审核";

        String applicantType = RequestUtil.getStringParameter(request, "applicant_type");
        String createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        PublicDbApply apply = new PublicDbApply();
        apply.setReason(reason);
        apply.setApplyTablename(applyTablename);
        apply.setStatus(status);
        apply.setApplicantType(applicantType);
        apply.setCreatedAt(createdAt);

        int result = publicDbApplyService.insertCheckApply(apply);
        if (result > 0) {
            return Result.success("申请已提交");
        } else {
            return Result.error("申请失败");
        }
    }

    @Action
    @RequestMapping(value = "/listPublicDbCheckApply", method = RequestMethod.GET)
    public Result<List<PublicDbApply>> listPublicDbCheckApply(HttpServletRequest request, HttpServletResponse response) {
        List<PublicDbApply> list = publicDbApplyService.listAllCheckApply();
        if (list == null || list.isEmpty()) {
            return Result.success(null);
        }
        return Result.success(list);
    }

    @RequestMapping("/test")
    public String test() {
        return "ok";
    }

    @Action
    @RequestMapping(value = "/listColumnMetaByTable", method = RequestMethod.GET)
    public Result<List<Map<String, Object>>> listColumnMetaByTable(HttpServletRequest request, HttpServletResponse response) {
        String tableName = RequestUtil.getStringParameter(request, "tableName");
        if (tableName == null || tableName.trim().isEmpty()) {
            return Result.error("参数tableName不能为空");
        }
        try {
            List<Map<String, Object>> data = publicDbApplyService.getColumnMetaByTable(tableName);
            return Result.success(data);
            } catch (Exception e) {
            return Result.error("查询 column_meta 失败: " + e.getMessage());
            }
        }

    @Action
    @RequestMapping(value = "/deleteByApplyTablename", method = RequestMethod.POST)
    public Result<String> deleteByApplyTablename(HttpServletRequest request, HttpServletResponse response) {
        String applyTablename = RequestUtil.getStringParameter(request, "apply_tablename");
        if (applyTablename == null || applyTablename.trim().isEmpty()) {
            return Result.error("参数apply_tablename不能为空");
        }
        try {
            int result = publicDbApplyService.deleteByApplyTablename(applyTablename);
            if (result > 0) {
                return Result.success("删除成功");
            } else {
                return Result.error("未找到对应记录或删除失败");
            }
        } catch (Exception e) {
            return Result.error("删除失败: " + e.getMessage());
    }
    }

    @Action
    @RequestMapping(value = "/listTeacherDatabaseApplications", method = RequestMethod.GET)
    public Result<List<Map<String, Object>>> listTeacherDatabaseApplications(HttpServletRequest request, HttpServletResponse response) {
        try {
            List<Map<String, Object>> list = teacherDatabaseApplicationService.listTeacherDatabaseApplications();
            return Result.success(list);
        } catch (Exception e) {
            return Result.error("查询失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/submitTeacherDatabaseApplication", method = RequestMethod.POST)
    public Result<String> submitTeacherDatabaseApplication(HttpServletRequest request, HttpServletResponse response) {
        String dbName = RequestUtil.getStringParameter(request, "db_name");
        String dbDesc = RequestUtil.getStringParameter(request, "db_desc");
        String courseId = RequestUtil.getStringParameter(request, "course_id");
        String dbType = RequestUtil.getStringParameter(request, "db_type");
        String permissionReason = RequestUtil.getStringParameter(request, "permission_reason");
        String applicantId = RequestUtil.getStringParameter(request, "applicant_id");
        String applicantType = RequestUtil.getStringParameter(request, "applicant_type");
        String status = "未审核";
        if (dbName == null || dbType == null) {
            return Result.error("数据库名称和类型不能为空");
        }
        int result = teacherDatabaseApplicationService.insertTeacherDatabaseApplication(dbName, dbDesc, courseId,
                dbType, permissionReason, status, applicantId, applicantType);
        if (result > 0) {
            return Result.success("申请已提交");
        } else {
            return Result.error("申请失败");
        }
    }

    @Action
    @RequestMapping(value = "/deleteTeacherDatabaseApplication", method = RequestMethod.POST)
    public Result<String> deleteTeacherDatabaseApplication(HttpServletRequest request, HttpServletResponse response) {
        String idStr = RequestUtil.getStringParameter(request, "id");
        Integer id = null;
        try {
            id = idStr != null ? Integer.valueOf(idStr) : null;
        } catch (NumberFormatException e) {
            return Result.error("参数id格式错误");
        }
        if (id == null) {
            return Result.error("参数id不能为空");
        }
        int result = teacherDatabaseApplicationService.deleteTeacherDatabaseApplicationById(id);
        if (result > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败或未找到记录");
        }
    }

    @Action
    @RequestMapping(value = "/submitStudentDatabaseApplication", method = RequestMethod.POST)
    public Result<String> submitStudentDatabaseApplication(HttpServletRequest request, HttpServletResponse response) {
        String dbName = RequestUtil.getStringParameter(request, "db_name");
        String dbDesc = RequestUtil.getStringParameter(request, "db_desc");
        String courseId = RequestUtil.getStringParameter(request, "course_id");
        String dbType = RequestUtil.getStringParameter(request, "db_type");
        String permissionReason = RequestUtil.getStringParameter(request, "permission_reason");
        String applicantId = RequestUtil.getStringParameter(request, "applicant_id");
        String applicantType = "student";
        String status = "申请中";
        if (dbName == null || dbType == null || applicantId == null) {
            return Result.error("数据库名称、类型和申请人ID不能为空");
        }
        DatabaseApplication application = new DatabaseApplication();
        application.setDb_name(dbName);
        application.setDb_desc(dbDesc);
        application.setCourse_id(courseId);
        application.setDb_type(dbType);
        application.setPermission_reason(permissionReason);
        application.setStatus(status);
        application.setApplicant_id(applicantId);
        application.setApplicant_type(applicantType);
        int result = databaseApplicationService.insert(application);
        if (result > 0) {
            return Result.success("申请已提交");
        } else {
            return Result.error("申请失败");
        }
    }

    // ==================== 文件资源管理相关方法 ====================

    @Action
    @RequestMapping(value = "/file/upload", method = RequestMethod.POST)
    public Result<FileResource> uploadFile(HttpServletRequest request, HttpServletResponse response) {
        try {
            // 获取文件上传参数
            String uploaderId = RequestUtil.getStringParameter(request, "uploaderId");
            String uploaderName = RequestUtil.getStringParameter(request, "uploaderName");
            String description = RequestUtil.getStringParameter(request, "description");
            
            // 获取上传的文件
            MultipartFile file = null;
            // 这里需要根据实际的框架来获取MultipartFile
            // 由于当前项目使用的是自定义框架，可能需要特殊处理
            
            if (file == null || file.isEmpty()) {
                return Result.error("请选择要上传的文件");
            }
            
            if (uploaderId == null || uploaderName == null) {
                return Result.error("上传人信息不能为空");
            }
            
            FileResource fileResource = fileResourceService.uploadFile(file, uploaderId, uploaderName, description);
            return Result.success(fileResource);
            
        } catch (Exception e) {
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/list", method = RequestMethod.GET)
    public Result<List<FileResource>> getFileList(HttpServletRequest request, HttpServletResponse response) {
        try {
            String pageStr = RequestUtil.getStringParameter(request, "page");
            String sizeStr = RequestUtil.getStringParameter(request, "size");
            
            int page = pageStr != null ? Integer.parseInt(pageStr) : 1;
            int size = sizeStr != null ? Integer.parseInt(sizeStr) : 10;
            
            List<FileResource> files = fileResourceService.getFileList(page, size);
            return Result.success(files);
            
        } catch (Exception e) {
            return Result.error("获取文件列表失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/search", method = RequestMethod.GET)
    public Result<List<FileResource>> searchFiles(HttpServletRequest request, HttpServletResponse response) {
        try {
            String keyword = RequestUtil.getStringParameter(request, "keyword");
            if (keyword == null || keyword.trim().isEmpty()) {
                return Result.error("搜索关键词不能为空");
            }
            
            List<FileResource> files = fileResourceService.searchFiles(keyword);
            return Result.success(files);
            
        } catch (Exception e) {
            return Result.error("搜索文件失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/category/{category}", method = RequestMethod.GET)
    public Result<List<FileResource>> getFilesByCategory(HttpServletRequest request, HttpServletResponse response) {
        try {
            String category = RequestUtil.getStringParameter(request, "category");
            if (category == null || category.trim().isEmpty()) {
                return Result.error("分类参数不能为空");
            }
            
            List<FileResource> files = fileResourceService.getFilesByCategory(category);
            return Result.success(files);
            
        } catch (Exception e) {
            return Result.error("获取分类文件失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/{id}", method = RequestMethod.GET)
    public Result<FileResource> getFileById(HttpServletRequest request, HttpServletResponse response) {
        try {
            String idStr = RequestUtil.getStringParameter(request, "id");
            if (idStr == null) {
                return Result.error("文件ID不能为空");
            }
            
            Long id = Long.parseLong(idStr);
            FileResource fileResource = fileResourceService.getFileById(id);
            
            if (fileResource == null) {
                return Result.error("文件不存在");
            }
            
            return Result.success(fileResource);
            
        } catch (Exception e) {
            return Result.error("获取文件详情失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/download/{id}", method = RequestMethod.GET)
    public void downloadFile(HttpServletRequest request, HttpServletResponse response) {
        try {
            String idStr = RequestUtil.getStringParameter(request, "id");
            if (idStr == null) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
            
            Long id = Long.parseLong(idStr);
            FileResource fileResource = fileResourceService.getFileById(id);
            
            if (fileResource == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            
            byte[] fileContent = fileResourceService.downloadFile(id);
            
            // 设置响应头
            response.setContentType(fileResource.getFileType());
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileResource.getFileName() + "\"");
            response.setContentLength(fileContent.length);
            
            // 写入文件内容
            response.getOutputStream().write(fileContent);
            response.getOutputStream().flush();
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    @Action
    @RequestMapping(value = "/file/{id}", method = RequestMethod.PUT)
    public Result<String> updateFile(HttpServletRequest request, HttpServletResponse response) {
        try {
            String idStr = RequestUtil.getStringParameter(request, "id");
            if (idStr == null) {
                return Result.error("文件ID不能为空");
            }
            
            Long id = Long.parseLong(idStr);
            String description = RequestUtil.getStringParameter(request, "description");
            String status = RequestUtil.getStringParameter(request, "status");
            
            FileResource fileResource = fileResourceService.getFileById(id);
            if (fileResource == null) {
                return Result.error("文件不存在");
            }
            
            if (description != null) {
                fileResource.setDescription(description);
            }
            if (status != null) {
                fileResource.setStatus(status);
            }
            
            boolean success = fileResourceService.updateFile(fileResource);
            if (success) {
                return Result.success("文件信息更新成功");
            } else {
                return Result.error("文件信息更新失败");
            }
            
        } catch (Exception e) {
            return Result.error("更新文件信息失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/{id}", method = RequestMethod.DELETE)
    public Result<String> deleteFile(HttpServletRequest request, HttpServletResponse response) {
        try {
            String idStr = RequestUtil.getStringParameter(request, "id");
            if (idStr == null) {
                return Result.error("文件ID不能为空");
            }
            
            Long id = Long.parseLong(idStr);
            boolean success = fileResourceService.deleteFile(id);
            
            if (success) {
                return Result.success("文件删除成功");
            } else {
                return Result.error("文件删除失败");
            }
            
        } catch (Exception e) {
            return Result.error("删除文件失败: " + e.getMessage());
        }
    }

    @Action
    @RequestMapping(value = "/file/stats", method = RequestMethod.GET)
    public Result<Map<String, Object>> getFileStats(HttpServletRequest request, HttpServletResponse response) {
        try {
            Map<String, Object> stats = fileResourceService.getFileStats();
            List<Map<String, Object>> categoryStats = fileResourceService.getCategoryStats();
            
            Map<String, Object> result = new HashMap<>();
            result.put("stats", stats);
            result.put("categoryStats", categoryStats);
            
            return Result.success(result);
            
        } catch (Exception e) {
            return Result.error("获取统计信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 根据数据库名查询 user_password 表中的账号密码信息
     */
    @Action
    @ApiOperation(value = "查询数据库账号密码", httpMethod = "GET", notes = "根据数据库名查询账号密码信息")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "databaseName", dataType = "string", value = "数据库名", required = true)
    })
    @ApiResponses({
        @ApiResponse(code = 200, message = "查询成功", response = Result.class)
    })
    @RequestMapping(value = "/getUserPasswordByDatabaseName", method = RequestMethod.GET)
    public Result<UserPassword> getUserPasswordByDatabaseName(HttpServletRequest request, HttpServletResponse response) {
        String databaseName = request.getParameter("databaseName");
        if (databaseName == null || databaseName.trim().isEmpty()) {
            return Result.error("参数databaseName不能为空");
        }
        UserPassword userPassword = userPasswordMapper.getUserPasswordByDatabaseName(databaseName);
        if (userPassword == null) {
            return Result.error("未找到对应的账号密码信息");
        }
        return Result.success(userPassword);
    }
}