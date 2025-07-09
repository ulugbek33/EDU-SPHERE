package uz.pdp.EduSphere.utils;

/**
 Created by: Mehrojbek
 DateTime: 12/06/25 20:31
 **/
public class CommonUtils {

    public static<T> T getOrDef(T value, T def){
        return value == null ? def : value;
    }

}
