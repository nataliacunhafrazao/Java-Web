public class SistemaVeiculos{public static void main(String[]args){
Veiculo v=new Veiculo();Automovel a=new Automovel();Carro c=new Carro();Moto m=new Moto();Bicicleta b=new Bicicleta();
System.out.println("Teste da classe Veiculo:");v.moverParaFrente();System.out.println("Velocidade: "+v.getVelocidade());v.frear();System.out.println("Velocidade após frear: "+v.getVelocidade());
System.out.println("\nTeste da classe Automovel:");a.ligar();a.moverParaFrente();System.out.println("Velocidade: "+a.getVelocidade());System.out.println("Está ligado? "+a.estaLigado());
System.out.println("\nTeste da classe Carro:");c.ligar();c.moverParaFrente();System.out.println("Marcha a frente? "+c.estaEmMarchaAFrente());c.moverParaTras();System.out.println("Marcha a frente após mover para trás? "+c.estaEmMarchaAFrente());
System.out.println("\nTeste da classe Moto:");m.ligar();m.moverParaFrente();System.out.println("Quantidade de pneus: "+m.getQtdePneus());
System.out.println("\nTeste da classe Bicicleta:");b.moverParaFrente();System.out.println("Quantidade de pneus: "+b.getQtdePneus());}}

class Veiculo {protected int velocidade;protected int qtdePneus;
public Veiculo(){this.velocidade=0;}
public int getVelocidade(){return velocidade;}
public int getQtdePneus(){return qtdePneus;}
public void aumentarVelocidade(){velocidade++;}
protected boolean estaEmMovimento(){return velocidade>0;}
public void parar(){velocidade=0;}
public void frear(){if(velocidade>0){velocidade--;}}
protected void mover(){if(estaEmMovimento()){aumentarVelocidade();}else{velocidade=1;}}
public void moverParaFrente(){mover();}}

class Automovel extends Veiculo{protected boolean marchaAFrente;private boolean ligado;
public Automovel(){super();this.marchaAFrente=true;this.ligado=false;}
public void ligar(){ligado=true;}
public boolean estaLigado(){return ligado;}
protected void engatarMarchaAFrente(){if(estaEmMovimento()){parar();}marchaAFrente=true;}
public void desligar(){parar();ligado=false;}
@Override public void moverParaFrente(){if(!ligado){ligar();}if(!marchaAFrente){engatarMarchaAFrente();}super.mover();}
public boolean estaEmMarchaAFrente(){return marchaAFrente;}}

class Carro extends Automovel{public Carro(){super();this.qtdePneus=4;}
protected void engatarMarchaARe(){if(estaEmMovimento()){parar();}marchaAFrente=false;}
public void moverParaTras(){if(!estaLigado()){ligar();}if(estaEmMarchaAFrente()){engatarMarchaARe();}mover();}}

class Moto extends Automovel{public Moto(){super();this.qtdePneus=2;}}

class Bicicleta extends Veiculo{public Bicicleta(){super();this.qtdePneus=2;}}
