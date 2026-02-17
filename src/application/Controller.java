package application;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.util.Duration;

public class Controller implements Initializable{

	@FXML private TextField txtBill, txtNPeople;
	@FXML private RadioButton rb5, rb10, rb15, rb20;
	@FXML private Button btnTip;
	@FXML private Label lblTipAmount, lblTotal, lblError;
	
	
	public void calculateTip(ActionEvent event) throws IOException {
		
		try {
			
			int divisor = 100;
			
			double rb5Text = Double.parseDouble(rb5.getText().substring(0, rb5.getText().length() - 1)) / divisor;
			double rb10Text = Double.parseDouble(rb10.getText().substring(0, rb10.getText().length() - 1)) / divisor;
			double rb15Text = Double.parseDouble(rb15.getText().substring(0, rb15.getText().length() - 1)) / divisor;
			double rb20Text = Double.parseDouble(rb20.getText().substring(0, rb20.getText().length() - 1)) / divisor;
			
			double billText = Double.parseDouble(txtBill.getText());
			int nPeople = Integer.parseInt(txtNPeople.getText());
			
			Tip newTip = new Tip(nPeople);
			
			// Calculate tip percentage per person
			if (rb5.isSelected()) {
				lblTipAmount.setText(String.format("%.2f", newTip.calcTip(billText, rb5Text)));
			} else if (rb10.isSelected()) {
				lblTipAmount.setText(String.format("%.2f", newTip.calcTip(billText, rb10Text)));
			} else if (rb15.isSelected()) {
				lblTipAmount.setText(String.format("%.2f", newTip.calcTip(billText, rb15Text)));
			} else {
				lblTipAmount.setText(String.format("%.2f", newTip.calcTip(billText, rb20Text)));
			}
			
			// Calculate total bill plus tip
			double tip = Double.parseDouble(lblTipAmount.getText());
			lblTotal.setText(String.format("%.2f", newTip.calcPerPerson(billText, tip)));
			
			
		} catch (NumberFormatException ex) {
			// TODO: handle exception
			lblError.setText("Please input a valid format.");
		    lblError.setVisible(true);
		    
			PauseTransition delay = new PauseTransition(Duration.seconds(6));
			delay.setOnFinished(ev -> lblError.setVisible(false));
			delay.play();
		}
		
	}
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		// TODO Auto-generated method stub
		rb5.setSelected(true);
	}
}
