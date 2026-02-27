public class TestBottle {
    public static void main(String[] args) {

        // สร้างขวด 3 ลิตร และ 5 ลิตร (เริ่มต้นน้ำ = 0)
        Bottle bottle3 = new Bottle(3, 0);
        Bottle bottle5 = new Bottle(5, 0);

        System.out.println("เริ่มต้นสถานะ");
        bottle3.showInfo();
        bottle5.showInfo();
        System.out.println("----------------------");

        // ขั้นตอนที่ 1 เติมน้ำเต็มขวด 3 ลิตร
        System.out.println("ขั้นตอนที่ 1: เติมน้ำเต็มขวด 3 ลิตร");
        System.out.println("ก่อนทำ:");
        bottle3.showInfo();
        bottle5.showInfo();

        bottle3.filled();

        System.out.println("หลังทำ:");
        bottle3.showInfo();
        bottle5.showInfo();
        System.out.println("----------------------");

        // ขั้นตอนที่ 2 เทน้ำจากขวด 3 ลิตร ลงไปที่ขวด 5 ลิตร ให้หมด
        System.out.println("ขั้นตอนที่ 2: เทน้ำจากขวด 3 ลิตร ลงขวด 5 ลิตรให้หมด");
        System.out.println("ก่อนทำ:");
        bottle3.showInfo();
        bottle5.showInfo();

        bottle3.pourAll(bottle5);

        System.out.println("หลังทำ:");
        bottle3.showInfo();
        bottle5.showInfo();
        System.out.println("----------------------");

        // ขั้นตอนที่ 3 เติมน้ำเต็มขวด 3 ลิตรอีกครั้ง
        System.out.println("ขั้นตอนที่ 3: เติมน้ำเต็มขวด 3 ลิตร");
        System.out.println("ก่อนทำ:");
        bottle3.showInfo();
        bottle5.showInfo();

        bottle3.filled();

        System.out.println("หลังทำ:");
        bottle3.showInfo();
        bottle5.showInfo();
        System.out.println("----------------------");

        // ขั้นตอนที่ 4 เทน้ำจากขวด 3 ลิตร ลงขวด 5 ลิตรจนกว่าจะเต็ม
        System.out.println("ขั้นตอนที่ 4: เทน้ำจากขวด 3 ลิตร ลงขวด 5 ลิตรจนเต็ม");
        System.out.println("ก่อนทำ:");
        bottle3.showInfo();
        bottle5.showInfo();

        bottle3.pourUntilFull(bottle5);

        System.out.println("หลังทำ:");
        bottle3.showInfo();
        bottle5.showInfo();
        System.out.println("----------------------");

        System.out.println("ผลลัพธ์สุดท้าย: ขวด 3 ลิตร จะเหลือน้ำ 1 ลิตร");
    }
}