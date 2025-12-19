package edu.sumdu.monopoly.gui;

import edu.sumdu.monopoly.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.Optional;
import java.util.Random;

public class MainFX extends Application implements MonopolyGUI {

    private TextArea messageArea;
    private Button btnRollDice;
    private Button btnEndTurn;
    private Button btnPurchase;
    private Button btnTrade;
    private Button btnBuyHouse;
    private Label statusLabel;

    private GameMaster master;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        master = GameMaster.instance();
        master.setGUI(this);
        master.setGameBoard(new GameBoardFull());

        primaryStage.setTitle("Monopoly - JavaFX Version");

        // Інтерфейс
        messageArea = new TextArea();
        messageArea.setEditable(false);
        messageArea.setPrefHeight(200);

        statusLabel = new Label("Welcome to Monopoly!");
        statusLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // Кнопки
        btnRollDice = new Button("Roll Dice");
        btnRollDice.setOnAction(e -> master.btnRollDiceClicked());

        btnEndTurn = new Button("End Turn");
        btnEndTurn.setOnAction(e -> master.btnEndTurnClicked());

        btnPurchase = new Button("Purchase Property");
        btnPurchase.setOnAction(e -> master.btnPurchasePropertyClicked());

        btnTrade = new Button("Trade");
        btnTrade.setOnAction(e -> master.btnTradeClicked());

        btnBuyHouse = new Button("Buy House");
        btnBuyHouse.setOnAction(e -> master.btnBuyHouseClicked());

        // Початковий стан кнопок
        setAllButtonsDisabled();

        // Панель управління
        HBox controls = new HBox(10, btnRollDice, btnPurchase, btnEndTurn, btnTrade, btnBuyHouse);
        controls.setAlignment(Pos.CENTER);
        controls.setPadding(new Insets(10));

        VBox root = new VBox(10, statusLabel, messageArea, controls);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 600, 400);
        primaryStage.setScene(scene);
        primaryStage.show();

        // Запуск налаштування гри
        Platform.runLater(this::setupGame);
    }

    private void setupGame() {
        TextInputDialog dialog = new TextInputDialog("2");
        dialog.setTitle("Game Setup");
        dialog.setHeaderText("Number of Players");
        dialog.setContentText("Enter number of players (2-8):");

        Optional<String> result = dialog.showAndWait();
        if (result.isPresent()) {
            try {
                int num = Integer.parseInt(result.get());
                if (num < 2 || num > 8) throw new NumberFormatException();

                master.setNumberOfPlayers(num);
                for (int i = 0; i < num; i++) {
                    master.getPlayer(i).setName("Player " + (i + 1));
                }
                master.startGame();
            } catch (NumberFormatException e) {
                showMessage("Invalid number. Setting to 2 players.");
                master.setNumberOfPlayers(2);
                master.getPlayer(0).setName("Player 1");
                master.getPlayer(1).setName("Player 2");
                master.startGame();
            }
        } else {
            Platform.exit();
        }
    }

    private void setAllButtonsDisabled() {
        btnRollDice.setDisable(true);
        btnEndTurn.setDisable(true);
        btnPurchase.setDisable(true);
        btnTrade.setDisable(true);
        btnBuyHouse.setDisable(true);
    }

    // --- Реалізація методів MonopolyGUI ---

    @Override
    public void enableEndTurnBtn(int playerIndex) {
        btnEndTurn.setDisable(false);
    }

    @Override
    public void enablePlayerTurn(int playerIndex) {
        btnRollDice.setDisable(false);
        statusLabel.setText("Turn: " + master.getPlayer(playerIndex).getName());
    }

    @Override
    public void enablePurchaseBtn(int playerIndex) {
        btnPurchase.setDisable(false);
    }

    @Override
    public int[] getDiceRoll() {
        // Симуляція кидка кубиків для GUI
        Random rand = new Random();
        return new int[]{rand.nextInt(6) + 1, rand.nextInt(6) + 1};
    }

    @Override
    public boolean isDrawCardButtonEnabled() { return false; }

    @Override
    public boolean isEndTurnButtonEnabled() { return !btnEndTurn.isDisabled(); }

    @Override
    public boolean isGetOutOfJailButtonEnabled() { return false; }

    @Override
    public boolean isTradeButtonEnabled(int i) { return !btnTrade.isDisabled(); }

    @Override
    public void movePlayer(int index, int from, int to) {
        showMessage(master.getPlayer(index).getName() + " moves from " + from + " to " + to);
    }

    @Override
    public RespondDialog openRespondDialog(TradeDeal deal) {
        // Заглушка, оскільки діалог вимагає окремого класу
        return new MockRespondDialog(deal);
    }

    @Override
    public TradeDialog openTradeDialog() {
        // Заглушка
        return new MockTradeDialog();
    }

    @Override
    public void setBuyHouseEnabled(boolean b) {
        btnBuyHouse.setDisable(!b);
    }

    @Override
    public void setDrawCardEnabled(boolean b) {
        // Кнопки для карток немає в цьому демо, але метод потрібен
    }

    @Override
    public void setEndTurnEnabled(boolean enabled) {
        btnEndTurn.setDisable(!enabled);
    }

    @Override
    public void setGetOutOfJailEnabled(boolean b) {
        // Можна додати кнопку GetOutOfJail аналогічно іншим
    }

    @Override
    public void setPurchasePropertyEnabled(boolean enabled) {
        btnPurchase.setDisable(!enabled);
    }

    @Override
    public void setRollDiceEnabled(boolean b) {
        btnRollDice.setDisable(!b);
    }

    @Override
    public void setTradeEnabled(int index, boolean b) {
        btnTrade.setDisable(!b);
    }

    @Override
    public void showBuyHouseDialog(Player currentPlayer) {
        showMessage("Buying house dialog opened (Mock)");
    }

    @Override
    public void showMessage(String string) {
        messageArea.appendText(string + "\n");
    }

    @Override
    public int showUtilDiceRoll() {
        Random rand = new Random();
        int roll = rand.nextInt(6) + 1 + rand.nextInt(6) + 1;
        showMessage("Utility Dice Roll: " + roll);
        return roll;
    }

    @Override
    public void startGame() {
        showMessage("Game Started!");
    }

    @Override
    public void update() {
        // Оновлення стану, якщо потрібно
    }
}