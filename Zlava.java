
public class Zlava
{
    protected String typZlavy;
    protected int percento;
    
    public Zlava(String typZlava, int percento){
        this.typZlavy=typZlava;
        this.percento=percento;
    }
    
    public void setTypZlavy(String typZlavy){
        this.typZlavy=typZlavy;
    }
    
    public void setPercento(int percento){
        this.percento=percento;
    }
    
    public String getTypZlavy(){
        return typZlavy;
    }
    
    public int getPercento(){
        return percento;
    }
}
