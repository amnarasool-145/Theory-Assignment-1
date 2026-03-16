public class CinemaBranch{
    String name,city,address;CinemaScreen[] screens;
    public CinemaBranch(String name,String city,String address,int screenCount){
        this.name=name;this.city=city;this.address=address;
        screens=new CinemaScreen[screenCount];
        for(int i=0;i<screenCount;i++){Movie m=new Movie("Movie "+(i+1),"Action",120,"7:00 PM");screens[i]=new CinemaScreen("cinema "+String.format("%02d",i+1),"TWO_D",m);}
    }
    public String toString(){StringBuilder sb=new StringBuilder();sb.append("\nBranch: "+name+" City:  "+city+" Address:  "+address+"\n");for(CinemaScreen s:screens)sb.append(s);return sb.toString();}
}