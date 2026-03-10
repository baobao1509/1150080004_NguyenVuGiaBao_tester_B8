package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class XepLoaiTest {

    @Test(description = "TC1: Branch N1-True -> Điểm không hợp lệ")
    public void testDiemKhongHopLe() {
        String actual = GradeCalculator.xepLoai(-1, false);
        Assert.assertEquals(actual, "Diem khong hop le", "Lỗi ở TC1: Phân loại điểm âm sai!");
    }

    @Test(description = "TC2: Branch N3-True -> Học lực Giỏi")
    public void testHocLucGioi() {
        String actual = GradeCalculator.xepLoai(9, false);
        Assert.assertEquals(actual, "Gioi", "Lỗi ở TC2: Phân loại học lực Giỏi sai!");
    }

    @Test(description = "TC3: Branch N5-True -> Học lực Khá")
    public void testHocLucKha() {
        String actual = GradeCalculator.xepLoai(8, false);
        Assert.assertEquals(actual, "Kha", "Lỗi ở TC3: Phân loại học lực Khá sai!");
    }

    @Test(description = "TC4: Branch N7-True -> Học lực Trung Bình")
    public void testHocLucTrungBinh() {
        String actual = GradeCalculator.xepLoai(6, false);
        Assert.assertEquals(actual, "Trung Binh", "Lỗi ở TC4: Phân loại học lực TB sai!");
    }

    @Test(description = "TC5: Branch N9-True -> Điểm yếu và có thi lại")
    public void testThiLai() {
        String actual = GradeCalculator.xepLoai(4, true);
        Assert.assertEquals(actual, "Thi lai", "Lỗi ở TC5: Phân loại trạng thái Thi lại sai!");
    }

    @Test(description = "TC6: Branch N9-False -> Điểm yếu, không thi lại, phải học lại")
    public void testYeuHocLai() {
        String actual = GradeCalculator.xepLoai(4, false);
        Assert.assertEquals(actual, "Yeu - Hoc lai", "Lỗi ở TC6: Phân loại trạng thái Học lại sai!");
    }
}
