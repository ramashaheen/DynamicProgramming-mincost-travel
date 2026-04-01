package application;

import java.io.File;
import java.nio.file.Files;

import javax.swing.JOptionPane;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class GUIDesign extends AnchorPane {
	static Initialize in = new Initialize();

    
	private Image image;
	private ImageView imageView;
	private Label label;

	private static Tab dataTab;
	private static Tab tableViewTab;
	private static Tab costTab;

	private static TextArea datatxtArea;
	private static TextArea tabletxtArea;
	private static TextArea resTxt;

	private static TextField txtfield;
	private static TextField txtfield1;
	private static TextField txtfield2;

	private static Button pickBtn;
	private static Button showTableBtn;
	private static Button backBtn;
	private static Button backbtn;
	private static Button loadBtn;
	private static Button calcbtn;
	private static Button back;
	private static Button clearbtn;
	private Button continuebtn;

	static FileChooser chooser = new FileChooser();
	static File file;

	public GUIDesign() {
		// Load the image
		image = new Image("file:src/passport-2714675_640.jpg");

		// Create ImageView and set the image
		imageView = new ImageView(image);
		imageView.setFitWidth(688.0);
		imageView.setFitHeight(640.0);
		imageView.setLayoutX(-1.0);
		imageView.setPickOnBounds(true);
		imageView.setPreserveRatio(true);

		label = new Label("Let's travel the world!");
		label.setAlignment(Pos.CENTER);
		label.setLayoutX(118.0);
		label.setLayoutY(43.0);
		label.setPrefWidth(377.0);
		label.setPrefHeight(53.0);
		label.setTextFill(Color.web("#152238"));
		Font font = Font.font("System Bold Italic", 36.0);
		label.setFont(font);
		this.setTopAnchor(label, 20.0);
		this.setLeftAnchor(label, 0.0);
		this.setRightAnchor(label, 0.0);

		continuebtn = new Button("Continue");
		continuebtn.setAlignment(Pos.CENTER);
		continuebtn.setLayoutX(266.0);
		continuebtn.setLayoutY(319.0);
		continuebtn.setMnemonicParsing(false);
		continuebtn.setPrefWidth(81.0);
		continuebtn.setPrefHeight(32.0);
		continuebtn.setStyle("-fx-background-color: #152238;");
		continuebtn.setTextFill(Color.WHITE);
		AnchorPane.setBottomAnchor(continuebtn, 20.0);
		AnchorPane.setLeftAnchor(continuebtn, 280.0);

		this.getChildren().addAll(imageView, label, continuebtn);

		Stage stage = new Stage();
		continuebtn.setOnAction(e -> {
			show(stage);
		});
	}

	public static void show(Stage primaryStage) {
		TabPane tabPane = new TabPane();

		// Create tabs and their contents
		dataTab = createDataTab();
		tableViewTab = createTableViewTab();
		costTab = createCostTab();

		pickBtn.setOnAction(e -> {
			try {
				chooser.setTitle("open file");
				file = chooser.showOpenDialog(primaryStage);
		     	txtfield.setText(file.getAbsolutePath()); // get the file path
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			

		});
		
		// Add tabs to the TabPane
		tabPane.getTabs().addAll(dataTab, tableViewTab, costTab);

		Scene scene = new Scene(tabPane, 688, 440);
		primaryStage.setScene(scene);
		primaryStage.setTitle("TabPane");
		primaryStage.show();
	}

	private static Tab createDataTab() {
		Tab tab = new Tab("Data");
		AnchorPane anchorPane = new AnchorPane();

	    pickBtn = new Button("Pick your file");
		pickBtn.setLayoutX(45);
        pickBtn.setLayoutY(11);
        pickBtn.setPrefSize(103, 34);
        pickBtn.setStyle("-fx-background-color: #5792EB; -fx-text-fill: white;");

        datatxtArea = new TextArea();
        datatxtArea.setLayoutX(97);
        datatxtArea.setLayoutY(56);
        datatxtArea.setPrefSize(434, 267);

        backBtn = new Button("Back");
        backBtn.setLayoutX(546);
        backBtn.setLayoutY(330);
        backBtn.setPrefSize(67, 35);
        backBtn.setStyle("-fx-background-color: #5792EB; -fx-text-fill: white;");

        txtfield = new TextField();
        txtfield.setLayoutX(156);
        txtfield.setLayoutY(10);
        txtfield.setPrefSize(310, 35);

        loadBtn = new Button("Load");
        loadBtn.setLayoutX(471);
        loadBtn.setLayoutY(11);
        loadBtn.setPrefSize(103, 34);
        loadBtn.setStyle("-fx-background-color: #5792EB; -fx-text-fill: white;");

		loadBtn.setOnAction(e->{
			if (file != null) { // checks if the file exist or not
				try {
					String fileContent = Files.readString(file.toPath());
					in.LoadData(file);
					datatxtArea.setText(fileContent); // if the file exists read the file
				} catch (Exception e1) { // exception if the file not found
					e1.printStackTrace();
				}
			}
			
			if(txtfield.getText()==null) {
				JOptionPane.showMessageDialog(null, " there is no file path eneterd ", "ERROR", JOptionPane.PLAIN_MESSAGE);

			}

		});

		anchorPane.getChildren().addAll(pickBtn, datatxtArea, backBtn, txtfield, loadBtn);
		tab.setContent(anchorPane);

		return tab;
	}

	private static Tab createTableViewTab() {
		Tab tab = new Tab("TableView");
		AnchorPane anchorPane = new AnchorPane();
		tab.setContent(anchorPane);

		showTableBtn = new Button("Show table");
		showTableBtn.setLayoutX(31);
		showTableBtn.setLayoutY(24);

		tabletxtArea = new TextArea();
		tabletxtArea.setLayoutX(146);
		tabletxtArea.setLayoutY(24);
		tabletxtArea.setPrefSize(424, 288);

		back = new Button("Back");
		back.setLayoutX(516);
		back.setLayoutY(326);

		clearbtn = new Button("Clear");
		clearbtn.setLayoutX(31);
		clearbtn.setLayoutY(272);
		return tab;
	}

	private static Tab createCostTab() {
		Tab tab = new Tab("Cost");
		AnchorPane anchorPane = new AnchorPane();

		txtfield1 = new TextField();
		txtfield1.setLayoutX(22.0);
		txtfield1.setLayoutY(37.0);
		txtfield1.setPrefSize(167.0, 35.0);
		txtfield1.setPromptText("Choose City");

		txtfield2 = new TextField();
		txtfield2.setLayoutX(22.0);
		txtfield2.setLayoutY(80.0);
		txtfield2.setPrefSize(166.0, 34.0);
		txtfield2.setPromptText("Choose another city");

		calcbtn = new Button("Calculate Cost");
		calcbtn.setStyle("-fx-background-color: #152238;");
		calcbtn.setTextFill(Color.WHITE);
		calcbtn.setLayoutX(74.0);
		calcbtn.setLayoutY(123.0);

		resTxt = new TextArea();
		resTxt.setLayoutX(229.0);
		resTxt.setLayoutY(30.0);
		resTxt.setPrefSize(337.0, 286.0);

		backbtn = new Button("Back");
		backbtn.setStyle("-fx-background-color: #152238;");
		backbtn.setTextFill(Color.WHITE);
		backbtn.setLayoutX(556.0);
		backbtn.setLayoutY(340.0);
		backbtn.setOnAction(e -> {
			Stage stage = (Stage) backbtn.getScene().getWindow();
			stage.close();
		});

		// Load the image
		Image image = new Image("file:src/travel.jpg");

		// Create ImageView and set the image
		ImageView imageView = new ImageView(image);
		imageView.setFitHeight(156.0);
		imageView.setFitWidth(182.0);
		imageView.setLayoutX(22.0);
		imageView.setLayoutY(173.0);

		anchorPane.getChildren().addAll(txtfield1, txtfield2, calcbtn, resTxt, imageView, backbtn);
		tab.setContent(anchorPane);
		return tab;
	}

	public Image getImage() {
		return image;
	}

	public ImageView getImageView() {
		return imageView;
	}

	public Label getLabel() {
		return label;
	}

	public Button getContinuebtn() {
		return continuebtn;
	}

	public static Tab getDataTab() {
		return dataTab;
	}

	public static Tab getTableViewTab() {
		return tableViewTab;
	}

	public static Tab getCostTab() {
		return costTab;
	}

	public static Button getPickBtn() {
		return pickBtn;
	}

	public static TextArea getDatatxtArea() {
		return datatxtArea;
	}

	public static Button getBackBtn() {
		return backBtn;
	}

	public static TextField getTxtfield() {
		return txtfield;
	}

	public static Button getLoadBtn() {
		return loadBtn;
	}

	public static Button getShowTableBtn() {
		return showTableBtn;
	}

	public static TextArea getTabletxtArea() {
		return tabletxtArea;
	}

	public static Button getBack() {
		return back;
	}

	public static Button getClearbtn() {
		return clearbtn;
	}

	public static TextField getTxtfield1() {
		return txtfield1;
	}

	public static TextField getTxtfield2() {
		return txtfield2;
	}

	public static Button getCalcbtn() {
		return calcbtn;
	}

	public static TextArea getResTxt() {
		return resTxt;
	}

	public static Button getBackbtn() {
		return backbtn;
	}

}