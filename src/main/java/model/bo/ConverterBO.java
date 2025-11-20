package model.bo;

import java.util.ArrayList;
import model.bean.Upload;
import model.dao.ConverterDAO;

public class ConverterBO {

    public ArrayList<Upload> getListFileConvert(String username) {
        return (new ConverterDAO()).getListFileConvert(username);
    }

    // ĐÃ SỬA: NHẬN ĐỦ 4 THAM SỐ
    public void saveHistory(String username, String fileNameUpload, String fileNameOutput, String fileNameOutputInServer) {
        (new ConverterDAO()).saveHistory(username, fileNameUpload, fileNameOutput, fileNameOutputInServer);
    }
}