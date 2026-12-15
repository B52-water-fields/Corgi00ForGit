import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class WT100_Stock_31_InventryDataArrayEntry{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static final int ColWhCd			=	0;	//倉庫コード
	static final int ColClCd			=	1;	//荷主コード
	static final int ColLoc			=	2;	//ロケ
	static final int ColtemCD			=	3;	//商品CD
	static final int ColLot			=	4;	//ロット
	static final int ColExpDate		=	5;	//賞味期限
	static final int ColActualDate	=	6;	//入荷日
	static final int ColAfterQty		=	7;	//調整後在庫
	static final int ColMsg			=	8;	//調整コメント
	
	public static void StockInventryDataArrayEntry(int x,int y,String TgtLoc) {
		Object[][] RtStockInventory	= WT100_Stock_30_Inventory.RtStockInventory();
		if(null==TgtLoc) {TgtLoc="";}
		
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		final JFrame main_fm 	= B100_FrameParts.FrameCreate(x,y,1140,770,"Corgi00在庫棚卸データ登録　WT100_Stock_31_InventryDataArrayEntry","ZK");
		JLabel userinfo 		= B100_FrameParts.UserInfo();
		JButton exit_btn 		= B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		JLabel LB_TgtLoc			= B100_FrameParts.JLabelSet(			  0, 50,100,20,"対象ロケ:"	,11,1);
		final JTextField TB_TgtLoc	= B100_FrameParts.JTextFieldSet(		100, 50,100,20,TgtLoc		,11,0);
		JLabel LB2_TgtLoc			= B100_FrameParts.JLabelSet(			200, 50,100,20,B100_DefaultVariable.SearchPrefix	,11,0);
		
		main_fm.add(LB_TgtLoc);
		main_fm.add(TB_TgtLoc);
		main_fm.add(LB2_TgtLoc);
		
		Object[][] DefinitionRt	= WT100_Stock_30_Inventory.DefinitionRt();
		
		JLabel LB_WhCd			= B100_FrameParts.JLabelSet(  30,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataWhCd][5]			,11,2);		//倉庫コード
		JLabel LB_ClCd			= B100_FrameParts.JLabelSet( 150,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataClCd][5]			,11,2);		//荷主コード
		JLabel LB_Loc			= B100_FrameParts.JLabelSet( 270,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataLoc][5]			,11,2);		//ロケ
		JLabel LB_ItemCD		= B100_FrameParts.JLabelSet( 390,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataItemCD][5]		,11,2);		//商品CD
		JLabel LB_Lot			= B100_FrameParts.JLabelSet( 510,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataLot][5]			,11,2);		//ロット
		JLabel LB_ExpDate		= B100_FrameParts.JLabelSet( 630,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataExpDate][5]		,11,2);		//賞味期限
		JLabel LB_ActualDate	= B100_FrameParts.JLabelSet( 750,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataActualDate][5]	,11,2);		//入荷日
		JLabel LB_AfterQty		= B100_FrameParts.JLabelSet( 870,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataAfterQty][5]		,11,2);		//調整後在庫
		JLabel LB_Msg			= B100_FrameParts.JLabelSet( 990,100,100,20,(String)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataMsg][5]			,11,2);		//調整コメント
		
		final JTextArea TB_WhCd			= B100_FrameParts.JTextAreaSet(11);		//倉庫コード
		final JTextArea TB_ClCd			= B100_FrameParts.JTextAreaSet(11);		//荷主コード
		final JTextArea TB_Loc			= B100_FrameParts.JTextAreaSet(11);		//ロケ
		final JTextArea TB_ItemCD		= B100_FrameParts.JTextAreaSet(11);		//商品CD
		final JTextArea TB_Lot			= B100_FrameParts.JTextAreaSet(11);		//ロット
		final JTextArea TB_ExpDate		= B100_FrameParts.JTextAreaSet(11);		//賞味期限
		final JTextArea TB_ActualDate	= B100_FrameParts.JTextAreaSet(11);		//入荷日
		final JTextArea TB_AfterQty		= B100_FrameParts.JTextAreaSet(11);		//調整後在庫
		final JTextArea TB_Msg			= B100_FrameParts.JTextAreaSet(11);		//調整コメント
		
		JScrollPane SPWhCd			= B100_FrameParts.JScrollPaneSet(  30,120,100,500,TB_WhCd);			//倉庫コード
		JScrollPane SPClCd			= B100_FrameParts.JScrollPaneSet( 150,120,100,500,TB_ClCd);			//荷主コード
		JScrollPane SPLoc			= B100_FrameParts.JScrollPaneSet( 270,120,100,500,TB_Loc);			//ロケ
		JScrollPane SPItemCD		= B100_FrameParts.JScrollPaneSet( 390,120,100,500,TB_ItemCD);			//商品CD
		JScrollPane SPLot			= B100_FrameParts.JScrollPaneSet( 510,120,100,500,TB_Lot);			//ロット
		JScrollPane SPExpDate		= B100_FrameParts.JScrollPaneSet( 630,120,100,500,TB_ExpDate);		//賞味期限
		JScrollPane SPActualDate	= B100_FrameParts.JScrollPaneSet( 750,120,100,500,TB_ActualDate);		//入荷日
		JScrollPane SPAfterQty		= B100_FrameParts.JScrollPaneSet( 870,120,100,500,TB_AfterQty);		//調整後在庫
		JScrollPane SPMsg			= B100_FrameParts.JScrollPaneSet( 990,120,100,500,TB_Msg);			//調整コメント
		
		final Object[] EntrySet = {
							 TB_WhCd		//倉庫コード
							,TB_ClCd		//荷主コード
							,TB_Loc			//ロケ
							,TB_ItemCD		//商品CD
							,TB_Lot			//ロット
							,TB_ExpDate		//賞味期限
							,TB_ActualDate	//入荷日
							,TB_AfterQty	//調整後在庫
							,TB_Msg			//調整コメント
							};
		
		
		main_fm.add(LB_WhCd);		//倉庫コード
		main_fm.add(LB_ClCd);		//荷主コード
		main_fm.add(LB_Loc);		//ロケ
		main_fm.add(LB_ItemCD);		//商品CD
		main_fm.add(LB_Lot);		//ロット
		main_fm.add(LB_ExpDate);	//賞味期限
		main_fm.add(LB_ActualDate);	//入荷日
		main_fm.add(LB_AfterQty);	//調整後在庫
		main_fm.add(LB_Msg);		//調整コメント
		
		main_fm.add(TB_WhCd);		//倉庫コード
		main_fm.add(TB_ClCd);		//荷主コード
		main_fm.add(TB_Loc);		//ロケ
		main_fm.add(TB_ItemCD);		//商品CD
		main_fm.add(TB_Lot);		//ロット
		main_fm.add(TB_ExpDate);	//賞味期限
		main_fm.add(TB_ActualDate);	//入荷日
		main_fm.add(TB_AfterQty);	//調整後在庫
		main_fm.add(TB_Msg);		//調整コメント
		
		main_fm.add(SPWhCd);		//倉庫コード
		main_fm.add(SPClCd);		//荷主コード
		main_fm.add(SPLoc);			//ロケ
		main_fm.add(SPItemCD);		//商品CD
		main_fm.add(SPLot);			//ロット
		main_fm.add(SPExpDate);		//賞味期限
		main_fm.add(SPActualDate);	//入荷日
		main_fm.add(SPAfterQty);	//調整後在庫
		main_fm.add(SPMsg);			//調整コメント
		
		//CSV取込ボタン
		JButton CsvGetBtn = B100_FrameParts.BtnSet(			 30,655,100,20,"csv取込"		,11);
		main_fm.add(CsvGetBtn);
		
		//Excel取込ボタン
		JButton ExcelGetBtn = B100_FrameParts.BtnSet(			150,655,100,20,"Excel取込"		,11);
		main_fm.add(ExcelGetBtn);
		
		//棚卸結果反映ボタン
		JButton InventoryKickBtn = B100_FrameParts.BtnSet(		990,655,100,20,"棚卸結果反映"	,11);
		main_fm.add(InventoryKickBtn);
		
		
		RenewFg = true;
		main_fm.setVisible(true);
		//CSV取込ボタン押下時の挙動
		CsvGetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;

					String[][] GetData = new String[0][0];
					DataGet(GetData,EntrySet);
					
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン押下時の挙動
		ExcelGetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					String[][] GetData = new String[0][0];
					DataGet(GetData,EntrySet);
					
					RenewFg = true;
				}
			}
		});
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
	
	private static void DataGet(String[][] GetData,Object[] EntrySet) {
		((JTextArea)EntrySet[ColWhCd]).setText("");		//倉庫コード
		((JTextArea)EntrySet[ColClCd]).setText("");		//荷主コード
		((JTextArea)EntrySet[ColLoc]).setText("");			//ロケ
		((JTextArea)EntrySet[ColtemCD]).setText("");		//商品CD
		((JTextArea)EntrySet[ColLot]).setText("");			//ロット
		((JTextArea)EntrySet[ColExpDate]).setText("");		//賞味期限
		((JTextArea)EntrySet[ColActualDate]).setText("");	//入荷日
		((JTextArea)EntrySet[ColAfterQty]).setText("");	//調整後在庫
		((JTextArea)EntrySet[ColMsg]).setText("");			//調整コメント
		
		if(null!=GetData&&0<GetData.length) {
			String SetWhCd			= "";	//倉庫コード
			String SetClCd			= "";	//荷主コード
			String SetLoc			= "";	//ロケ
			String SettemCD			= "";	//商品CD
			String SetLot			= "";	//ロット
			String SetExpDate		= "";	//賞味期限
			String SetActualDate	= "";	//入荷日
			String SetAfterQty		= "";	//調整後在庫
			String SetMsg			= "";	//調整コメント
			for(int i=0;i<GetData.length;i++) {
				SetWhCd			= SetWhCd 		+ GetData[i][ColWhCd]			+"\n";		//倉庫コード
				SetClCd			= SetClCd		+ GetData[i][ColClCd]			+"\n";		//荷主コード
				SetLoc			= SetLoc 		+ GetData[i][ColLoc]			+"\n";		//ロケ
				SettemCD		= SettemCD 		+ GetData[i][ColtemCD]			+"\n";		//商品CD
				SetLot			= SetLot 		+ GetData[i][ColLot]			+"\n";		//ロット
				SetExpDate		= SetExpDate 	+ GetData[i][ColExpDate]		+"\n";		//賞味期限
				SetActualDate	= SetActualDate	+ GetData[i][ColActualDate]	+"\n";		//入荷日
				SetAfterQty		= SetAfterQty 	+ GetData[i][ColAfterQty]		+"\n";		//調整後在庫
				SetMsg			= SetMsg 		+ GetData[i][ColMsg]			+"\n";		//調整コメント
			}
			((JTextArea)EntrySet[ColWhCd]).setText(SetWhCd);				//倉庫コード
			((JTextArea)EntrySet[ColClCd]).setText(SetClCd);				//荷主コード
			((JTextArea)EntrySet[ColLoc]).setText(SetLoc);					//ロケ
			((JTextArea)EntrySet[ColtemCD]).setText(SettemCD);				//商品CD
			((JTextArea)EntrySet[ColLot]).setText(SetLot);					//ロット
			((JTextArea)EntrySet[ColExpDate]).setText(SetExpDate);			//賞味期限
			((JTextArea)EntrySet[ColActualDate]).setText(SetActualDate);	//入荷日
			((JTextArea)EntrySet[ColAfterQty]).setText(SetAfterQty);		//調整後在庫
			((JTextArea)EntrySet[ColMsg]).setText(SetMsg);					//調整コメント
		}
	}
	
	
}