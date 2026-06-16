package com.ruoyi.system.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.system.config.properties.WeatherProperties;
import com.ruoyi.system.domain.SysArea;
import com.ruoyi.system.domain.vo.WeatherVo;
import com.ruoyi.system.mapper.SysAreaMapper;
import com.ruoyi.system.service.IWeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherServiceImpl implements IWeatherService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private WeatherProperties weatherProperties;

    @Autowired
    private SysAreaMapper sysAreaMapper;

    @Override
    public WeatherVo getCurrentWeather(String ip) {

        String key = weatherProperties.getKey();

        // =========================
        // 1. IP → adcode（高德IP定位）
        // =========================
        String ipUrl =
                "https://restapi.amap.com/v3/ip"
                + "?ip=" + ip
                + "&key=" + key;

        String ipResult =
                restTemplate.getForObject(ipUrl, String.class);

        JSONObject ipJson = JSON.parseObject(ipResult);

        String adcode = ipJson.getString("adcode");

        System.out.println(adcode);

        // 防御处理
        if (adcode == null) {
            adcode = "320100"; // 默认南京
        }

        // =========================
        // 2. 查询本地城市表 sys_area
        // =========================
        SysArea area = sysAreaMapper.selectByAdcode(adcode);

        String cityName = (area != null)
                ? area.getName()
                : ipJson.getString("city");

        // =========================
        // 3. 天气接口
        // =========================
        String weatherUrl =
                "https://restapi.amap.com/v3/weather/weatherInfo"
                + "?city=" + adcode
                + "&key=" + key;

        String weatherResult =
                restTemplate.getForObject(weatherUrl, String.class);

        JSONObject weatherJson =
                JSON.parseObject(weatherResult);

        JSONObject live =
                weatherJson.getJSONArray("lives").getJSONObject(0);

        // =========================
        // 4. 封装返回
        // =========================
        WeatherVo vo = new WeatherVo();

        vo.setCity(cityName);
        vo.setWeather(live.getString("weather"));
        vo.setTemperature(live.getString("temperature"));
        vo.setHumidity(live.getString("humidity"));
        vo.setWindDirection(live.getString("winddirection"));
        vo.setWindPower(live.getString("windpower"));
        vo.setReportTime(live.getString("reporttime"));

        return vo;
    }

}