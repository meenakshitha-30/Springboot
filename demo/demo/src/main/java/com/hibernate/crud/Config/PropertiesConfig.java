package com.hibernate.crud.Config;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
public class PropertiesConfig {
    private static final Properties PROPERTIES = new Properties();
    private static final PropertiesConfig instance = new PropertiesConfig();
    private PropertiesConfig()
    {
        List<String> filesToLoad =
                List.of("hibernate.properties","message.properties");

        filesToLoad.forEach(String->{
            InputStream inputStream=getClass()
                    .getClassLoader()
                    .getResourceAsStream(files);

            try{
                if(inputStream!=null){
                    try{

                    }

                    }catch(){

                    }
                }
            }catch(){

    }
    public static PropertiesConfig getInstance()
    {
        return instance;
    }

    public static Properties getProperties(String Key)
    {
        return PROPERTIES.getProperty(Key);
    }
}