package com.ruoyi.web.controller.system;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.system.domain.vo.WeatherVo;
import com.ruoyi.system.service.IWeatherService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private IWeatherService weatherService;

    @GetMapping("/current")
    public AjaxResult current(HttpServletRequest request) {

        String ip = IpUtils.getIpAddr(request);

        if ( "".equals(ip) ||  "127.0.0.1".equals(ip) || null == ip) {
            ip = "117.88.71.20";
        }

        WeatherVo weather =
                weatherService.getCurrentWeather(ip);
        return AjaxResult.success(weather);
    }
}