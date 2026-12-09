import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class WT100_Stock_31_InventryDataArrayEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	public static void StockInventryDataArrayEntry(int x,int y,String TgtLoc) {
		Object[][] RtStockInventory	= WT100_Stock_30_Inventory.RtStockInventory();
		if(null==TgtLoc) {TgtLoc="";}
		
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		final JFrame main_fm 	= B100_FrameParts.FrameCreate(x,y,1200,770,"Corgi00在庫棚卸データ選択　WT100_Stock_31_InventryDataArrayEntry","ZK");
		JLabel userinfo 		= B100_FrameParts.UserInfo();
		JButton exit_btn 		= B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		JLabel LB_TgtLoc		= B100_FrameParts.JLabelSet(			  0, 25,100,20,"対象ロケ:"	,11,1);
		final JTextField TB_TgtLoc	= B100_FrameParts.JTextFieldSet(	100, 25,100,20,TgtLoc	,11,0);									//対象ロケ
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				WT100_Stock_30_Inventory.StockInventory(0,0,null,"");
			}
		});
	}
}