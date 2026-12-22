package com.hr.automation.utils;

import net.datafaker.Faker;
import java.util.Locale;
import java.util.UUID;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DataGenerator {
    private static final Faker FAKER = new Faker(Locale.ENGLISH);
    private DataGenerator() {}
    public static String firstName() { return FAKER.name().firstName(); }
    public static String middleName() { return FAKER.name().firstName(); }
    public static String lastName() { return FAKER.name().lastName(); }
    public static String employeeId() { return "E" + UUID.randomUUID().toString().replace("-", "").substring(0, 9).toUpperCase(); }
    public static String username() { return ("ess" + UUID.randomUUID().toString().replace("-", "").substring(0, 10)).toLowerCase(); }
    public static String strongPassword() { return "Aa1!" + UUID.randomUUID().toString().replace("-", "").substring(0, 14); }
    public static Path validJpeg() throws IOException {
        Path file=Files.createTempFile("orangehrm-avatar-", ".jpg");
        BufferedImage image=new BufferedImage(2,2,BufferedImage.TYPE_INT_RGB);
        ImageIO.write(image,"jpg",file.toFile()); file.toFile().deleteOnExit(); return file;
    }
    public static Path unsupportedExecutable() throws IOException {
        Path file=Files.createTempFile("orangehrm-invalid-", ".exe");
        Files.write(file,new byte[]{'M','Z',0,0,1,2,3,4}); file.toFile().deleteOnExit(); return file;
    }
    public static Path oversizedJpeg() throws IOException {
        Path file=Files.createTempFile("orangehrm-large-", ".jpg");
        Files.write(file,new byte[1024*1024+1]); file.toFile().deleteOnExit(); return file;
    }
}
