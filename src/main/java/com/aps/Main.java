package com.aps;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {

        // Khởi tạo Tomcat
        Tomcat tomcat = new Tomcat();

        // Cấu hình port
        tomcat.setPort(8080);

        // Cấu hình thư mục làm việc
        tomcat.setBaseDir("target/tomcat");

        // Tạo Web Application
        String docBase = new File("src/main/webapp")
                .getAbsolutePath();

        Context context = tomcat.addContext("", docBase);

        // Đăng ký Servlet
        Tomcat.addServlet(
                context,
                "helloServlet",
                new HelloServlet()
        );

        // Mapping URL
        context.addServletMappingDecoded(
                "/hello",
                "helloServlet"
        );

        // Khởi động Tomcat
        tomcat.getConnector();
        tomcat.start();

        System.out.println(
                "Tomcat is running at http://localhost:8080"
        );

        // Giữ chương trình tiếp tục chạy
        tomcat.getServer().await();
    }
}
