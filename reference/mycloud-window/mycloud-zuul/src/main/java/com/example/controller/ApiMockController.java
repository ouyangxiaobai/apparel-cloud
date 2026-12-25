package com.example.controller;


import com.example.feign.MockService;
import com.example.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * mock数据
 */
@RestController
@RequestMapping("/api")
public class ApiMockController {
    @Autowired
    private MockService mockService;

    @RequestMapping("/{name}")
    public String createShareUrl(@PathVariable String name){
        String result = mockService.getData(name);
        System.out.println("mock数据 name:"+result);
        return result;
    }
    @RequestMapping("/getMenu")
    public String getMenu(){
        return "{ \"code\":200, \"msg\":\"\", \"data\":[ { \"id\":\"120\", \"pid\":0, \"title\":\"首页\", \"icon\":\"appstore-o\", \"url\":\"home\", \"file_path\":\"home\", \"params\":\"\", \"node\":\"#\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"2018-09-30 16:30:01\", \"is_inner\":false, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"home\" }, { \"id\":\"121\", \"pid\":0, \"title\":\"网盘\", \"icon\":\"project\", \"url\":\"#\", \"file_path\":\"disk/files\", \"params\":\"\", \"node\":\"disk/files\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":true, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"disk/files\", \"children\":[ { \"id\":\"126\", \"pid\":121, \"title\":\"文件\", \"icon\":\"\", \"url\":\"disk/files\", \"file_path\":\"disk/files\", \"params\":\"\", \"node\":\"disk/files\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"内页\", \"fullUrl\":\"disk/files\" }, { \"id\":\"125\", \"pid\":121, \"title\":\"概览\", \"icon\":\"\", \"url\":\"disk/overview\", \"file_path\":\"disk/overview\", \"params\":\"\", \"node\":\"disk/overview\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"内页\", \"fullUrl\":\"disk/overview\" } ] }, { \"id\":\"160\", \"pid\":0, \"title\":\"分享\", \"icon\":\"team\", \"url\":\"share\", \"file_path\":\"share\", \"params\":\"\", \"node\":\"share/index\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":null, \"is_inner\":true, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"share\" }, { \"id\":\"161\", \"pid\":0, \"title\":\"资源库\", \"icon\":\"setting\", \"url\":\"disk\", \"file_path\":\"disk\", \"params\":\"\", \"node\":\"disk/index\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":null, \"is_inner\":true, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"disk\" }, { \"id\":\"169\", \"pid\":0, \"title\":\"关注用户\", \"icon\":\"appstore-o\", \"url\":\"followuser\", \"file_path\":\"followuser\", \"params\":\"\", \"node\":\"followuser/index\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":null, \"is_inner\":true, \"values\":\"\", \"show_slider\":false, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"followuser\" }, { \"id\":\"124\", \"pid\":0, \"title\":\"更多\", \"icon\":\"setting\", \"url\":\"#\", \"file_path\":\"#\", \"params\":\"\", \"node\":\"#\", \"sort\":100, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":1, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"#\", \"children\":[ { \"id\":\"148\", \"pid\":124, \"title\":\"个人管理\", \"icon\":\"user\", \"url\":\"#\", \"file_path\":\"#\", \"params\":\"\", \"node\":\"#\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":1, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"#\", \"children\":[ { \"id\":\"149\", \"pid\":148, \"title\":\"个人设置\", \"icon\":\"\", \"url\":\"account/setting/base\", \"file_path\":\"account/setting/base\", \"params\":\"\", \"node\":\"project/index/editpersonal\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":1, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"account/setting/base\" }, { \"id\":\"150\", \"pid\":148, \"title\":\"安全设置\", \"icon\":\"\", \"url\":\"account/setting/security\", \"file_path\":\"account/setting/security\", \"params\":\"\", \"node\":\"project/index/editpersonal\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":null, \"is_inner\":true, \"values\":\"\", \"show_slider\":1, \"statusText\":\"使用中\", \"innerText\":\"内页\", \"fullUrl\":\"account/setting/security\" } ] }, { \"id\":\"125\", \"pid\":124, \"title\":\"消息通知\", \"icon\":\"unlock\", \"url\":\"#\", \"file_path\":\"#\", \"params\":\"\", \"node\":\"#\", \"sort\":10, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":1, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"#\", \"children\":[ { \"id\":\"126\", \"pid\":125, \"title\":\"系统公告\", \"icon\":\"\", \"url\":\"notify/notice\", \"file_path\":\"notify/notice\", \"params\":\"\", \"node\":\"project/notify/index\", \"sort\":0, \"status\":1, \"create_by\":0, \"create_at\":\"0000-00-00 00:00:00\", \"is_inner\":false, \"values\":\"\", \"show_slider\":true, \"statusText\":\"使用中\", \"innerText\":\"导航\", \"fullUrl\":\"notify/notice\" } ] } ] } ] }";
    }
    @RequestMapping("/getOperateLog")
    public String getOperateLog(){
        return "{ \"code\":200, \"msg\":\"\", \"data\":{ \"list\":[ { \"id\":\"1\", \"userName\":\"管理员\", \"operation\":\"获取服务器信息\", \"createTime\":\"2023-10-09 22:26:05\" }, { \"id\":\"2\", \"userName\":\"管理员\", \"operation\":\"获取服务器信息\", \"createTime\":\"2023-10-09 22:26:05\" }, { \"id\":\"3\", \"userName\":\"管理员\", \"operation\":\"获取服务器信息\", \"createTime\":\"2023-10-09 22:26:05\" }, { \"id\":\"4\", \"userName\":\"管理员\", \"operation\":\"获取服务器信息\", \"createTime\":\"2023-10-09 22:26:05\" }, { \"id\":\"5\", \"userName\":\"管理员\", \"operation\":\"获取服务器信息\", \"createTime\":\"2023-10-09 22:26:05\" } ] } }";
    }
    @RequestMapping("/getIndexData")
    public String getIndexData(){
        return "{ \"code\":200, \"msg\":\"\", \"data\":{ \"shareNum\":22, \"fileNum\":100, \"rankdatas\":[ { \"日期\":\"1月\", \"数量\":\"3\" }, { \"日期\":\"2月\", \"数量\":\"5\" }, { \"日期\":\"3月\", \"数量\":\"9\" }, { \"日期\":\"4月\", \"数量\":\"4\" }, { \"日期\":\"5月\", \"数量\":\"11\" }, { \"日期\":\"6月\", \"数量\":\"10\" }, { \"日期\":\"7月\", \"数量\":\"11\" }, { \"日期\":\"8月\", \"数量\":\"2\" }, { \"日期\":\"9月\", \"数量\":\"4\" }, { \"日期\":\"10月\", \"数量\":\"8\" }, { \"日期\":\"11月\", \"数量\":\"7\" }, { \"日期\":\"12月\", \"数量\":\"2\" } ], \"ranks\":[ { \"name\":\"服装企业公司 1号员工\", \"total\":1234.56 }, { \"name\":\"服装企业公司 2号员工\", \"total\":1134.56 }, { \"name\":\"服装企业公司 3号员工\", \"total\":1034.56 }, { \"name\":\"服装企业公司 4号员工\", \"total\":934.56 } ] } }";
    }
}
