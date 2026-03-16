public class Seat{
    String seatID;SeatType seatType;String row;boolean isAvailable=false;
    public Seat(SeatType type,String row,int seatNumber){
        this.seatID=row+String.format("%02d",seatNumber);
        this.seatType=type;this.row=row;
    }
    public String getSeatID(){return seatID;}
    public String getRow(){return row;}
    public boolean isAvailable(){return isAvailable;}
    public String toString(){return String.format("%s %s %s %.0f %b",seatID,seatType,row,seatType.price,isAvailable);}
}
enum SeatType{Regular(10),Premium(15),VIP(20);double price;SeatType(double price){this.price=price;}}