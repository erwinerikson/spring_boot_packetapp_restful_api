package id.my.apm.spring_boot_restful_api.infrastructure.utils;

import java.io.InputStream;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.springframework.http.HttpStatus;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;

public final class AppUtils {
    
    private AppUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static LocalDateTime dateFormatter(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            LocalDateTime lDateTime = LocalDateTime.parse(dateStr, formatter);
            return lDateTime;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date format must be correct");
        }
    }

    public static LocalDateTime dateStart(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate localDate = LocalDate.parse(dateStr, formatter);
            LocalDateTime startOfDay = localDate.atStartOfDay();
            return startOfDay;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date format must be correct");
        }
    }

    public static LocalDateTime dateEnd(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate localDate = LocalDate.parse(dateStr, formatter);
            LocalDateTime startOfNextDay = localDate.plusDays(1).atStartOfDay();
            return startOfNextDay;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date format must be correct");
        }
    }

    public static String getNextId(String maxId) {
        
        if (maxId == null) {
            return "PK0000000001";
        }
        
        return "PK" + (Integer.parseInt(maxId.substring(2)) + 1);
    }

    public static void fileTypeValidation(MultipartFile file) {
        List<String> allowedType = Arrays.asList("image/png", "image/jpeg", "image/jpg");

        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image cannot be empty!");
        }

        if (!allowedType.contains(file.getContentType())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only image files (PNG, JPG) are allowed!");
        }
    }

    public static void checkingFileContents(MultipartFile file) {
        try (InputStream input = file.getInputStream()) {
            BufferedImage image = ImageIO.read(input);
            if (image == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only image files (PNG, JPG) are allowed!");
            }
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only image files (PNG, JPG) are allowed!");
        }
    }

    public static String saveImage(MultipartFile file) {
        final String UPLOAD_DIR = "./uploads/images/";
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        String url = request.getRequestURL().toString().replace(request.getRequestURI(), "");
       final String LINK_URL = url + "/uploads/images/";
        String uniqueFileName;

        try {
            String originalFileName = file.getOriginalFilename();
            uniqueFileName = UUID.randomUUID().toString() + "_" + originalFileName;

            Path path = Paths.get(UPLOAD_DIR + uniqueFileName);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            return LINK_URL + uniqueFileName;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to upload image");
        }
    }

    public static List<Integer> transactions(
        Integer totalDeliveryPrice,
        Integer totalPricePaidInCash,
        Integer totalShippingCost
    ) {
        List<Integer> ids = new ArrayList<>();

        ids.add(totalDeliveryPrice * 1000);
        ids.add(totalPricePaidInCash * 1000);
        Integer valueRemainingDeliveryMoney = (totalDeliveryPrice - totalPricePaidInCash) * 1000;
        ids.add(valueRemainingDeliveryMoney);
        ids.add(totalShippingCost * 1000);
        Double feeShippingCost = (totalShippingCost * 0.2) * 1000;
        Integer valueTotalFeeShippingCost = feeShippingCost.intValue();
        ids.add(valueTotalFeeShippingCost);
        Integer setTotalTransactions = valueRemainingDeliveryMoney + valueTotalFeeShippingCost;
        ids.add(setTotalTransactions);

        return ids;
    }

    public static Long next30Days() {
        return System.currentTimeMillis() + (1000L * 60 * 60 * 24 * 30);
    }
}
