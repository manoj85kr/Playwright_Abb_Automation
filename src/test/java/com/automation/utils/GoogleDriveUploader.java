package com.automation.utils;

import com.google.api.client.googleapis.auth.oauth2.GoogleCredential;
import com.google.api.client.http.FileContent;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveScopes;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.Permission;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;

public class GoogleDriveUploader {
    private static final String APPLICATION_NAME = "Automation Report Uploader";
    private static final String SERVICE_ACCOUNT_KEY_PATH = "src/test/resources/drive-service-account.json";
    private static final String FOLDER_ID = null; // Set to a Drive folder ID or null for root

    private static Drive getDriveService() throws IOException, GeneralSecurityException {
        GoogleCredential credential = GoogleCredential.fromStream(
                new java.io.FileInputStream(SERVICE_ACCOUNT_KEY_PATH))
                .createScoped(Collections.singleton(DriveScopes.DRIVE));
        return new Drive.Builder(
                credential.getTransport(),
                credential.getJsonFactory(),
                credential)
                .setApplicationName(APPLICATION_NAME)
                .build();
    }

    public static String uploadFileAndGetLink(String filePath) throws IOException, GeneralSecurityException {
        Drive driveService = getDriveService();
        java.io.File fileToUpload = new java.io.File(filePath);
        File fileMetadata = new File();
        fileMetadata.setName(fileToUpload.getName());
        if (FOLDER_ID != null) {
            fileMetadata.setParents(Collections.singletonList(FOLDER_ID));
        }
        FileContent mediaContent = new FileContent("text/html", fileToUpload);
        File uploadedFile = driveService.files().create(fileMetadata, mediaContent)
                .setFields("id,webViewLink")
                .execute();

        // Set permission: anyone with the link can view
        Permission permission = new Permission()
                .setType("anyone")
                .setRole("reader");
        driveService.permissions().create(uploadedFile.getId(), permission).execute();

        return uploadedFile.getWebViewLink();
    }
} 