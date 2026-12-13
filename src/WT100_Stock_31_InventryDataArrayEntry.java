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
		final JFrame main_fm 	= B100_FrameParts.FrameCreate(x,y,1200,770,"Corgi00在庫棚卸データ登録　WT100_Stock_31_InventryDataArrayEntry","ZK");
		JLabel userinfo 		= B100_FrameParts.UserInfo();
		JButton exit_btn 		= B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		JLabel LB_TgtLoc		= B100_FrameParts.JLabelSet(			  0, 25,100,20,"対象ロケ:"	,11,1);
		final JTextField TB_TgtLoc	= B100_FrameParts.JTextFieldSet(	100, 25,100,20,TgtLoc	,11,0);									//対象ロケ
		JLabel LB2_TgtLoc		= B100_FrameParts.JLabelSet(			200, 25,100,20,B100_DefaultVariable.SearchPrefix	,11,1);
		
		main_fm.add(LB_TgtLoc);
		main_fm.add(TB_TgtLoc);
		main_fm.add(LB2_TgtLoc);
		
		Object[][] DefinitionRt	= WT100_Stock_30_Inventory.DefinitionRt();
		/*
		
		JLabel LB_ClDeliNo	= B100_FrameParts.JLabelSet(  30,120,100,20,"荷主予定番号"		,11,2);
		JLabel LB_ClDeCd	= B100_FrameParts.JLabelSet( 150,120,100,20,"荷主届先"			,11,2);
		JLabel LB_ClItemCd	= B100_FrameParts.JLabelSet( 270,120,100,20,"荷主商品コード"	,11,2);
		JLabel LB_lot		= B100_FrameParts.JLabelSet( 390,120,100,20,"ロット"			,11,2);
		JLabel LB_ExpDate	= B100_FrameParts.JLabelSet( 510,120,100,20,"消費期限"			,11,2);
		JLabel LB_PlanQty	= B100_FrameParts.JLabelSet( 630,120,100,20,"予定数量"			,11,2);
		JLabel LB_HdCom		= B100_FrameParts.JLabelSet( 750,120,100,20,"ヘッダコメント"	,11,2);
		JLabel LB_MsCom		= B100_FrameParts.JLabelSet( 870,120,100,20,"明細コメント"		,11,2);
		
		final JTextArea TB_ClDeliNo	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_ClDeCd	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_ClItemCd	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_lot		= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_ExpDate	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_PlanQty	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_HdCom	= B100_FrameParts.JTextAreaSet(11);
		final JTextArea TB_MsCom	= B100_FrameParts.JTextAreaSet(11);
		
		JScrollPane SPClDeliNo	= B100_FrameParts.JScrollPaneSet(  30,140,100,500,TB_ClDeliNo);
		JScrollPane SPClDeCd	= B100_FrameParts.JScrollPaneSet( 150,140,100,500,TB_ClDeCd);
		JScrollPane SPClItemCd	= B100_FrameParts.JScrollPaneSet( 270,140,100,500,TB_ClItemCd);
		JScrollPane SPlot		= B100_FrameParts.JScrollPaneSet( 390,140,100,500,TB_lot);
		JScrollPane SPExpDate	= B100_FrameParts.JScrollPaneSet( 510,140,100,500,TB_ExpDate);
		JScrollPane SPPlanQty	= B100_FrameParts.JScrollPaneSet( 630,140,100,500,TB_PlanQty);
		JScrollPane SPHdCom		= B100_FrameParts.JScrollPaneSet( 750,140,100,500,TB_HdCom);
		JScrollPane SPMsCom		= B100_FrameParts.JScrollPaneSet( 870,140,100,500,TB_MsCom);
		
		TB_ClDeCd.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_ClItemCd.setBackground(B100_FrameParts.SelectColer("Entry"));
		TB_PlanQty.setBackground(B100_FrameParts.SelectColer("Entry"));
		
		*/
		
		
		
		
		
		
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