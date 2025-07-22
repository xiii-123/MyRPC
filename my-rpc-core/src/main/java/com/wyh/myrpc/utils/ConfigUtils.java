package com.wyh.myrpc.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.Dict;
import cn.hutool.setting.dialect.Props;
import cn.hutool.setting.yaml.YamlUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
public class ConfigUtils {
    public static <T> T loadConfig(Class<T> tClass, String prefix) throws IOException {
        return loadConfig(tClass, prefix, "");
    }

    private static <T> T loadConfig(Class<T> tClass, String prefix, String environment) throws IOException {
        String baseName = "application";
        if (!environment.isEmpty()) {
            baseName += "-" + environment;
        }

        // 1. 尝试加载 YAML 文件（优先）
        String yamlPath = baseName + ".yml";
        try {
            Dict yamlDict = YamlUtil.loadByPath(yamlPath);
            if (yamlDict != null && yamlDict.get(prefix) != null) {
                return BeanUtil.copyProperties(yamlDict.getBean(prefix), tClass);
            }
        } catch (Exception e) {
            // YAML 加载失败时可以选择记录日志或忽略
            System.err.println("YAML config loading failed: " + e.getMessage());
        }

        // 2. 如果 YAML 加载失败，则加载 properties 文件
        String propertiesPath = baseName + ".properties";
        Props props = new Props(propertiesPath);
        return props.toBean(tClass, prefix);
    }

}
