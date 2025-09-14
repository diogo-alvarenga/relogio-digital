import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjetoRelogioDigital extends Application{

	final DateTimeFormatter FORMATADOR = DateTimeFormatter.ofPattern("HH:mm:ss");

	@Override
	public void start(Stage palco){

		//javac --module-path "%PATH_TO_FX%" --add-modules javafx.controls ProjetoRelogioDigital.java

		//remove o titulo do programa
		//palco.initStyle(StageStyle.UNDECORATED);

		//deixa sempre o programa na frente
		palco.setAlwaysOnTop(true);

		Label rotuloTempo = new Label();
		rotuloTempo.setStyle("-fx-font-size: 30pt; -fx-text-fill: yellow;");

		/*Criação do KeyFrame
		o keyframe Define um momento especifico da animação e o que deve acontecer nesse momento
		ele recebe dois objetos, sendo o primeiro um objeto do tipo Duration que diz o tempo 
		que irá começar
		o segundo argumento é um objeto ActionEvent, que sera o que acontece quando comecar*/
			/*no tempo zero(quando iniciar) jogue na label
			 a data local formatada*/
		KeyFrame keyFrameAtualizar = new KeyFrame(Duration.ZERO, e ->{
			rotuloTempo.setText(LocalDateTime.now().format(FORMATADOR));

		});

		/*Criação de outro Keyframe, ele irá definir o intervalo de atualização*/
			/*Atualize a cada 1 segundo*/
		KeyFrame keyFrameIntervalo = new KeyFrame(Duration.seconds(1));

		//Criação da TimeLine e adição dos KeyFrames
		Timeline relogio = new Timeline();
		relogio.getKeyFrames().addAll(keyFrameAtualizar, keyFrameIntervalo);

		/*Definimos que a ação de atualizar o rotulo com a hora atual
		vai acontecer a cade segundo, para sempre*/
		relogio.setCycleCount(Animation.INDEFINITE);
		relogio.play(); //inicia a timeline

		VBox vboxLayout = new VBox(rotuloTempo);
		vboxLayout.setAlignment(Pos.CENTER);
		vboxLayout.setStyle("-fx-background-color: black;");

		Scene cena = new Scene(vboxLayout,250,100);

		palco.setTitle("Relogio Digital");
		palco.setScene(cena);
		palco.show();

	}

	public static void main(String[] args){
		launch(args);
	}
}