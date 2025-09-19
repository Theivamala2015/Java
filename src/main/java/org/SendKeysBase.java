package org;

import org.openqa.selenium.By;

public class SendKeysBase extends BaseClass {

    private String city = "Madurai";


    public static void main(String[] args) {

        BaseClass base = new BaseClass();
        base.launchBrowser("Chrome","https://www.bing.com/");
        sentText(By.xpath("//textarea[@id='sb_form_q']"),"Madurai");


    }
}
