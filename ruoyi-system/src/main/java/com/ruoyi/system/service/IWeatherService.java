package com.ruoyi.system.service;

import com.ruoyi.system.domain.vo.WeatherVo;

public interface IWeatherService {

    WeatherVo getCurrentWeather(String ip);

}