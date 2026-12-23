import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class A00001_WorkMain{
	static int SetX;
	static int SetY;
	public static void WorkMain(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}

		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,820,770,"Corgi00業務メニュー","");
		
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00業務メニュー.png");
			}
		});
		
		/*************************************/
		/*************************************/
		//入荷パネル
		JPanel PN_AboutArrival 	= B100_FrameParts.JPanelSet(				 10, 40,380,210,"NK");
		JLabel LB_AboutArrival 	= B100_FrameParts.JLabelSet(				 10,  0,150,20,"入荷メニュー",11,0);
		PN_AboutArrival.add(LB_AboutArrival);
		
		//入荷予定検索
		JButton ArrivalPlanSearch = B100_FrameParts.BtnSet(				 20, 25,120,20,"入荷予定検索",11);
		PN_AboutArrival.add(ArrivalPlanSearch);
		
		//入荷検品
		JButton Arrival = B100_FrameParts.BtnSet(							 20, 50,120,20,"入荷検品",11);
		PN_AboutArrival.add(Arrival);
		
		//入荷実績検索
		JButton ArrivalSearch = B100_FrameParts.BtnSet(					 20,125,120,20,"入荷実績検索",11);
		PN_AboutArrival.add(ArrivalSearch);
		
		//強制入庫
		JButton ArrivalForceEntry = B100_FrameParts.BtnSet(				150, 25,120,20,"強制入庫",11);
		PN_AboutArrival.add(ArrivalForceEntry);
		
		
		
		/*************************************/
		/*************************************/
		//出荷予定パネル
		JPanel PN_AboutDeliveryPlan 	= B100_FrameParts.JPanelSet(		410, 40,380,210,"SPPlan");
		JLabel LB_AboutDeliveryPlan 	= B100_FrameParts.JLabelSet(		 10,  0,150,20,"出荷予定メニュー",11,0);
		PN_AboutDeliveryPlan.add(LB_AboutDeliveryPlan);
		
		//出荷指示一括登録
		JButton OkuriSomeEntry = B100_FrameParts.BtnSet(					 20, 25,120,20,"指示一括登録",9);
		PN_AboutDeliveryPlan.add(OkuriSomeEntry);
		
		//出荷指示一括（任意）登録
		JButton OkuriAnySomeEntry = B100_FrameParts.BtnSet(				 20, 50,120,20,"指示一括(任意)登録",9);
		PN_AboutDeliveryPlan.add(OkuriAnySomeEntry);
		
		/*************************************/
		/*************************************/
		//在庫パネル
		JPanel PN_Stock 	= B100_FrameParts.JPanelSet(					 10,260,380,210,"ZK");
		JLabel LB_Stock 	= B100_FrameParts.JLabelSet(					 10,  0,150,20,"在庫メニュー",11,0);
		PN_Stock.add(LB_Stock);
		
		//在庫検索
		JButton StockSearch = B100_FrameParts.BtnSet(						 20, 25,120,20,"在庫検索",11);
		PN_Stock.add(StockSearch);
		
		//在庫調整履歴
		JButton StockAdjust = B100_FrameParts.BtnSet(						 20, 50,120,20,"在庫調整履歴",11);
		PN_Stock.add(StockAdjust);
		
		//在庫移動履歴
		JButton StockMove = B100_FrameParts.BtnSet(						 20, 75,120,20,"在庫移動履歴",11);
		PN_Stock.add(StockMove);
		
		//在庫棚卸
		JButton StockInventory = B100_FrameParts.BtnSet(					150, 25,120,20,"在庫棚卸",11);
		PN_Stock.add(StockInventory);
		
		/*************************************/
		/*************************************/
		//配車パネル
		JPanel PN_AboutHaisya 	= B100_FrameParts.JPanelSet(				410,260,380,210,"HS");
		JLabel LB_AboutHaisya 	= B100_FrameParts.JLabelSet(				 10,  0,150,20,"配車メニュー",11,0);
		PN_AboutHaisya.add(LB_AboutHaisya);
		
		//配送コース設定
		JButton AssortSet = B100_FrameParts.BtnSet(					 20, 25,120,20,"配送コース設定",11);
		PN_AboutHaisya.add(AssortSet);
		
		
		
		/*************************************/
		/*************************************/
		//出荷パネル
		JPanel PN_Ship 	= B100_FrameParts.JPanelSet(						 10,480,380,210,"SP");
		JLabel LB_Ship 	= B100_FrameParts.JLabelSet(						 10,  0,150,20,"出荷メニュー",11,0);
		PN_Ship.add(LB_Ship);
		
		//出荷指示検索
		JButton OkuriHdSearch = B100_FrameParts.BtnSet(					 20, 25,120,20,"出荷指示検索",11);
		PN_Ship.add(OkuriHdSearch);
		
		//在庫引当
		JButton ShipPlovision = B100_FrameParts.BtnSet(					 20, 50,120,20,"在庫引当",11);
		PN_Ship.add(ShipPlovision);
		
		//在庫引落
		JButton ShipPlovisionFix = B100_FrameParts.BtnSet(					 20,175,120,20,"出荷確定",11);
		PN_Ship.add(ShipPlovisionFix);
		
		//強制出荷
		JButton ShipForceEntry = B100_FrameParts.BtnSet(					150, 25,120,20,"強制出庫",11);
		PN_Ship.add(ShipForceEntry);
			
		/*************************************/
		/*************************************/
		//その他パネル
		JPanel PN_Other 	= B100_FrameParts.JPanelSet(					410,480,380,210,"White");
		JLabel LB_Other 	= B100_FrameParts.JLabelSet(					 10,  0,150,20,"その他メニュー",11,0);
		PN_Other.add(LB_Other);
		
		//在庫履歴
		JButton WarehouseHistory = B100_FrameParts.BtnSet(					 20, 25,120,20,"在庫履歴",11);
		PN_Other.add(WarehouseHistory);

		main_fm.add(PN_AboutArrival);
		main_fm.add(PN_AboutDeliveryPlan);
		main_fm.add(PN_Stock);
		main_fm.add(PN_AboutHaisya);
		main_fm.add(PN_Ship);
		main_fm.add(PN_Other);
		
		//テスト用
		JButton TestBtn = B100_FrameParts.BtnSet(20,700,120,20,"テスト",11);
		main_fm.add(TestBtn);
		
		
		
		main_fm.setVisible(true);
		
		//入荷予定検索
		ArrivalPlanSearch.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_ArrivalPlan_00_Search.ArrivalPlanSearch(0,0);
			}
		});
		
		//入荷実績検索
		ArrivalSearch.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Arrival_00_Search.ArrivalSearch(0,0);
			}
		});
		
		//入荷検品
		Arrival.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Arrival_10_Entry.ArrivalEntry(0,0,A00000_Main.ClWh,A00000_Main.ClCd,null);
			}
		});
		
		//強制入庫
		ArrivalForceEntry.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Arrival_20_ForceEntry.ArrivalForceEntry(0,0);
			}
		});
		
		//在庫検索
		StockSearch.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Stock_00_Search.StockSearch(0,0);
			}
		});
		
		//在庫調整履歴
		StockAdjust.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_StockAdjust_00_Search.StockAdjustSearch(0,0);
			}
		});
		
		//在庫移動履歴
		StockMove.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_StockMove_00_Search.StockMoveSearch(0, 0);
			}
		});
		
		//在庫棚卸
		StockInventory.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Stock_30_Inventory.StockInventory(0, 0,null,"");
			}
		});
		
		//出荷指示検索
		OkuriHdSearch.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_OkuriHd_00_Search.OkuriHdSearch(0,0);
			}
		});
		
		//出荷指示一括登録
		OkuriSomeEntry.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_OkuriData_04_SomeEntry.OkuriDataSomeEntry(0,0);
			}
		});
		//出荷指示一括（任意）登録
		OkuriAnySomeEntry.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Okuridata_10_AnySomeEntry.OkuridataAnySomeEntry(0,0);
			}
		});
		
		//強制出荷
		ShipForceEntry.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				String TgtLoc			= "";
				String TgtItemCd		= "";
				String TgtLot			= "";
				String TgtExpDate		= "";
				String TgtActualDate	= "";
				WT100_Ship_20_ForceEntry.ShipForceEntry(0,0,A00000_Main.ClWh,A00000_Main.ClCd,TgtLoc,TgtItemCd,TgtLot,TgtExpDate,TgtActualDate);
			}
		});
		
		//在庫引当
		ShipPlovision.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_ShipPlovisionKick.ShipPlovisionKick(0,0);
			}
		});
		
		//在庫引落
		ShipPlovisionFix.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_ShipFixKick.ShipFixKick(0,0);
			}
		});
		
		//在庫履歴
		WarehouseHistory.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_WarehouseHistorySearch.WarehouseHistorySearch(0,0);
			}
		});
		
		//配送コース設定
		AssortSet.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				
				WT100_AssortSet_00_Main.AssortSet(0,0);
			}
		});

		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				
				A00001_MainMenu.MainMenu(0, 0);
			}
		});
		
		//テスト用
		TestBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e) {
				System.out.println("TEST");
			}
		});
	}
}