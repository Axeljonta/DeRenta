package com.EnRenta_Back.testdata;

public class TestData {
    //URLS --------------------------------------------------------
    public static final String BASE_URL = "http://localhost:5173/";
    public static final String HOME_URL = BASE_URL + "Home";
    public static final String ADMIN_SAVE_CAR = BASE_URL + "admin/save-car";
    public static final String MODELOS_URL = BASE_URL + "modelos";
    public static final String LOGIN_URL = BASE_URL + "login";
    public static final String ADMIN_CAR_LIST = BASE_URL + "admin/list-cars";
    //Path variable
    public static String getDetailCarUrl(String id){
        return BASE_URL + "cars/" + id;
    };

    //DATOS FORM admin/save-car------------------------------------
    public static final String TEST_BRAND = "Toyota";
    public static final String TEST_DESCRIPTION = "Lorem ipsum lorem ipsum lorem ipsum";
    public static final String TEST_URL = "https://resizer.iproimg.com/unsafe/768x/filters:format(webp):quality(75):max_bytes(102400)/https://assets.iprofesional.com/assets/jpg/2024/12/589588.jpg";
    public static final String CATEGORY = "DEPORTIVO";
    public static final String TEST_PRICE_PER_DAY = "100";

    // DATOS USUARIO PRECARGADO
    public static final String TEST_USER_EMAIL = "axeljonta+42@gmail.com";
    public static final String TEST_USER_PASSWORD = "Contraseña1";
    public static final String TEST_USER_FIRST_NAME = "Axel";
    public static final String TEST_USER_LAST_NAME = "Jontade";
    public static final String TEST_ADMIN_EMAIL ="admin@rentacar.com";
    public static final String TEST_ADMIN_PASSWORD = "Admin1234!";

}
