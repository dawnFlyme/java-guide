package com.ocr;

import com.tencentcloudapi.cii.v20210408.CiiClient;
import com.tencentcloudapi.cii.v20210408.models.CreateStructureTaskInfo;
import com.tencentcloudapi.cii.v20210408.models.CreateStructureTaskRequest;
import com.tencentcloudapi.cii.v20210408.models.CreateStructureTaskResponse;
import com.tencentcloudapi.cii.v20210408.models.DescribeStructureResultRequest;
import com.tencentcloudapi.cii.v20210408.models.DescribeStructureResultResponse;
import com.tencentcloudapi.cii.v20210408.models.UploadMedicalFileRequest;
import com.tencentcloudapi.cii.v20210408.models.UploadMedicalFileResponse;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.profile.HttpProfile;

import java.io.File;
import java.io.FileInputStream;

public class TencentOrcApi {

    private static CiiClient client;


    static {

        System.setProperty("org.apache.commons.logging.Log", "org.apache.commons.logging.impl.Log4JLogger");

        Credential cred = new Credential("AKIDMo59yZx72jFWdV9YjhQuAByWpukNQK0S", "HLDsKXWIrENHwNaZJq9D2cx3uWu3ye7M");
        HttpProfile httpProfile = new HttpProfile();
        httpProfile.setEndpoint("cii.tencentcloudapi.com");

        ClientProfile clientProfile = new ClientProfile();
        clientProfile.setHttpProfile(httpProfile);
        clientProfile.setDebug(true);


        client = new CiiClient(cred, "ap-beijing-fsi", clientProfile);
    }


    public static void main(String[] args) {


//        uploadDataFile();


//        createStructureTask();
//
        queryStructureTaskResult();
    }


    public static void uploadDataFile() {
        try {
            // 实例化一个请求对象,每个接口都会对应一个request对象
            UploadMedicalFileRequest req = new UploadMedicalFileRequest();

            req.setFile(file2Byte("E:\\ALearn\\java-guide\\src\\main\\java\\com\\ocr\\test_image2.pdf"));

            // 返回的resp是一个UploadMedicalFileResponse的实例，与请求对象对应
            UploadMedicalFileResponse resp = client.UploadMedicalFile(req);
            // 输出json格式的字符串回包
            System.out.println(UploadMedicalFileResponse.toJsonString(resp));
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static byte[] file2Byte(String filePath) {
        byte[] fileBytes = null;
        FileInputStream fis = null;
        try {
            File file = new File(filePath);
            fis = new FileInputStream(file);
            fileBytes = new byte[(int) file.length()];
            fis.read(fileBytes);
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileBytes;
    }


    public static void createStructureTask() {
        try {


            //{"FileKey":"100022943538/original_upload_dir/100022943538_e937ce83-53dc-47d3-90d2-8be3c7da415d.jpg","RequestId":"e937ce83-53dc-47d3-90d2-8be3c7da415d"}


            //PDF
            //{"FileKey":"100022943538/original_upload_dir/100022943538_5ab9f7b7-995e-4b1b-8851-314af02fc2de.pdf","RequestId":"5ab9f7b7-995e-4b1b-8851-314af02fc2de"}

            //2{"FileKey":"100022943538/original_upload_dir/100022943538_64786898-7da3-49a9-8eb0-812e76b91bdf.jpg","RequestId":"64786898-7da3-49a9-8eb0-812e76b91bdf"}
            String fileKey1 = "100022943538/original_upload_dir/100022943538_dfa81d04-7545-4a81-a04e-e6b147ca295f.pdf";
            String fileKey2 = "100022943538/original_upload_dir/100022943538_64786898-7da3-49a9-8eb0-812e76b91bdf.jpg";

            CreateStructureTaskRequest req = new CreateStructureTaskRequest();

            req.setServiceType("Structured");


            CreateStructureTaskInfo createStructureTaskInfo = new CreateStructureTaskInfo();
            createStructureTaskInfo.setTaskType("HealthReport");
            createStructureTaskInfo.setFileList(new String[]{fileKey1});


            CreateStructureTaskInfo[] createStructureTaskInfos = new CreateStructureTaskInfo[]{createStructureTaskInfo};
            req.setTaskInfos(createStructureTaskInfos);


            // 返回的resp是一个CreateStructureTaskResponse的实例，与请求对象对应
            CreateStructureTaskResponse resp = client.CreateStructureTask(req);
            // 输出json格式的字符串回包
            System.out.println(CreateStructureTaskResponse.toJsonString(resp));
        } catch (TencentCloudSDKException e) {
            System.out.println(e.toString());
        }
    }


    public static void queryStructureTaskResult() {
        try {


            //{"MainTaskId":"Mxccixbzyuww","RequestId":"b5720785-adb7-498e-a5b1-50b21f22279a"}


            // 实例化一个请求对象,每个接口都会对应一个request对象
            DescribeStructureResultRequest req = new DescribeStructureResultRequest();

            req.setMainTaskId("My4cuna0mlts");

            // 返回的resp是一个DescribeStructureResultResponse的实例，与请求对象对应
            DescribeStructureResultResponse resp = client.DescribeStructureResult(req);
            // 输出json格式的字符串回包

            String s = DescribeStructureResultResponse.toJsonString(resp);
            System.out.println(s);

        } catch (TencentCloudSDKException e) {
            System.out.println(e.toString());
        }
    }
}
