package com.browserStack;

import org.testng.annotations.Test;

public class FirstPge extends BaseTest {

    @Test
    public void testVendorTextsAndClick() {
        FirstPage firstpage = new FirstPage(driver);

        // Verify vendor texts
        firstpage.verifyVendorText();

        // Click the Sign In button
        firstpage.click(firstpage.signIn);
        firstpage.click(firstpage.username);
        firstpage.enterkeys(firstpage.)
        firstpage.click(firstpage.password);
        firstpage.click(firstpage.loginButton);
        

        // Or directly: firstpage.signIn.click();
    }
}
