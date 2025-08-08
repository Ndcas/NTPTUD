package sessionbeans;

import java.util.ArrayList;
import javax.ejb.Local;
import models.PhanHoi;

@Local
public interface PhanHoiSBLocal {

    PhanHoi add(String hoTen, String email, String noiDung);
    
    ArrayList<PhanHoi> find();
}
