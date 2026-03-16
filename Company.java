public class Company{
    String name;CinemaBranch[] branches;
    public Company(String name,int branchCount){this.name=name;branches=new CinemaBranch[branchCount];for(int i=0;i<branchCount;i++)branches[i]=new CinemaBranch("Branch "+(i+1),"Lahore","Main Road",2);}
    public String toString(){StringBuilder sb=new StringBuilder();sb.append("Company: "+name+"\n");for(CinemaBranch b:branches)sb.append(b);return sb.toString();}
}