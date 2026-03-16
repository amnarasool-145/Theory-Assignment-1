public class CinemaScreen{
    String name,type;Seat[][] seats;Movie movie;
    public CinemaScreen(String name,String type,Movie movie){
        this.name=name;this.type=type;this.movie=movie;
        seats=new Seat[5][];seats[0]=new Seat[10];seats[1]=new Seat[11];seats[2]=new Seat[12];seats[3]=new Seat[13];seats[4]=new Seat[14];
        char rowChar='A';int seatCounter=0;
        for(int i=0;i<seats.length;i++){
            SeatType typeRow=(i==0)?SeatType.Regular:(i<=2?SeatType.Premium:SeatType.VIP);
            for(int j=0;j<seats[i].length;j++)seats[i][j]=new Seat(typeRow,String.valueOf(rowChar),seatCounter++);
            rowChar++;
        }
    }
    public String toString(){
        StringBuilder sb=new StringBuilder();
        sb.append("\nScreen:  "+name+" Type: "+type+"\n\nMovie:  "+movie+"\n\nSeats:\n");
        for(int i=0;i<seats.length;i++){for(int j=0;j<seats[i].length;j++)sb.append(seats[i][j]+" | ");sb.append("\n");}
        return sb.toString();
    }
}