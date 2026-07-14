package com.docker.testing.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.docker.testing.base.BaseTest;

public class DockerMartTest extends BaseTest {

    @Test
    public void verifyDockerMartTitle() {

        page.openWebsite();

        String actualTitle = page.getTitle();

        System.out.println("Page Title: " + actualTitle);

        Assert.assertEquals(actualTitle, "DockerMart - Home");
    }
}