package org;

public class TakeShotBase {
    public static void main(String[] args) throws InterruptedException {
        BaseClass base = new BaseClass();
        base.launchBrowser("chrome","https://www.bing.com/?PC=U806");
        Thread.sleep(3000);
        base.takeScreenshot("HomePage");



    }



}
