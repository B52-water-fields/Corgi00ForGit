import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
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
	static final int ColItemCD			=	3;	//商品CD
	static final int ColLot			=	4;	//ロット
	static final int ColExpDate		=	5;	//賞味期限
	static final int ColActualDate	=	6;	//入荷日
	static final int ColAfterQty		=	7;	//調整後在庫
	static final int ColMsg			=	8;	//調整コメント
	
	public static void StockInventryDataArrayEntry(int x,int y,final String TgtLoc,String[][] InventoryData) {
		Object[][] RtStockInventory	= WT100_Stock_30_Inventory.RtStockInventory();
		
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
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00在庫棚卸データ登録.png");
			}
		});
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
		
		TB_Loc.setBackground(B100_FrameParts.SelectColer("Entry"));		//ロケ
		TB_ItemCD.setBackground(B100_FrameParts.SelectColer("Entry"));		//商品CD
		TB_Lot.setBackground(B100_FrameParts.SelectColer("Entry"));		//ロット
		TB_AfterQty.setBackground(B100_FrameParts.SelectColer("Entry"));	//調整後在庫
		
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
		if(null!=InventoryData && 0<InventoryData.length) {
			GetDataSet(EntrySet,InventoryData);
		}
		
		main_fm.add(LB_WhCd);		//倉庫コード
		main_fm.add(LB_ClCd);		//荷主コード
		main_fm.add(LB_Loc);		//ロケ
		main_fm.add(LB_ItemCD);		//商品CD
		main_fm.add(LB_Lot);		//ロット
		main_fm.add(LB_ExpDate);	//賞味期限
		main_fm.add(LB_ActualDate);	//入荷日
		main_fm.add(LB_AfterQty);	//調整後在庫
		main_fm.add(LB_Msg);		//調整コメント
		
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
		
		//一回全消去ボタン
		JButton AllClearBtn = B100_FrameParts.BtnSet(			270,655,100,20,"一回全消去"		,11);
		main_fm.add(AllClearBtn);
		
		//棚卸結果反映ボタン
		JButton InventoryKickBtn = B100_FrameParts.BtnSet(		990,655,100,20,"棚卸結果取込"	,11);
		main_fm.add(InventoryKickBtn);
		
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//棚卸結果反映ボタン押下時の挙動
		InventoryKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					Object[][] DefinitionRt	= WT100_Stock_30_Inventory.DefinitionRt();
					
					String[] GetWhCd		= TB_WhCd.getText().split("\n");		//倉庫コード
					String[] GetClCd		= TB_ClCd.getText().split("\n");		//荷主コード
					String[] GetLoc			= TB_Loc.getText().split("\n");			//ロケ
					String[] GetItemCD		= TB_ItemCD.getText().split("\n");		//商品CD
					String[] GetLot			= TB_Lot.getText().split("\n");			//ロット
					String[] GetExpDate		= TB_ExpDate.getText().split("\n");		//賞味期限
					String[] GetActualDate	= TB_ActualDate.getText().split("\n");	//入荷日
					String[] GetAfterQty	= TB_AfterQty.getText().split("\n");	//調整後在庫
					String[] GetMsg			= TB_Msg.getText().split("\n");			//調整コメント
					
					int MaxRowCount = 0;
					if(MaxRowCount<GetWhCd.length){			//倉庫コード
						MaxRowCount = GetWhCd.length;
					}
					if(MaxRowCount<GetClCd.length){			//荷主コード
						MaxRowCount = GetClCd.length;
					}
					if(MaxRowCount<GetLoc.length){			//ロケ
						MaxRowCount = GetLoc.length;
					}
					if(MaxRowCount<GetItemCD.length){		//商品CD
						MaxRowCount = GetItemCD.length;
					}
					if(MaxRowCount<GetLot.length){			//ロット
						MaxRowCount = GetLot.length;
					}
					if(MaxRowCount<GetExpDate.length){		//賞味期限
						MaxRowCount = GetExpDate.length;
					}
					if(MaxRowCount<GetActualDate.length){	//入荷日
						MaxRowCount = GetActualDate.length;
					}
					if(MaxRowCount<GetAfterQty.length){		//調整後在庫
						MaxRowCount = GetAfterQty.length;
					}
					if(MaxRowCount<GetMsg.length){			//調整コメント
						MaxRowCount = GetMsg.length;
					}
					
					Object[][] CheckData = new Object[MaxRowCount][DefinitionRt.length];
					
					for(int i01=0;i01<CheckData.length;i01++) {
						for(int i02=0;i02<DefinitionRt.length;i02++) {
							switch((String)DefinitionRt[i02][0]) {
								case "String":
									CheckData[i01][i02]	= "";
									break;
								case "int":
									CheckData[i01][i02]	= (int)0;
									break;
								case "Float":
									CheckData[i01][i02]	= (float)0;
									break;
								case "Date":
									CheckData[i01][i02]	= "";
									break;
								case "DateTime":
									CheckData[i01][i02]	= "";
									break;
								default:
									break;
							}
						}
					}
					for(int i=0;i<GetWhCd.length;i++){			//倉庫コード
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataWhCd][3]]	= B100_TextControl.Trim(GetWhCd[i]);
					}
					for(int i=0;i<GetClCd.length;i++){			//荷主コード
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataClCd][3]]	= B100_TextControl.Trim(GetClCd[i]);
					}
					for(int i=0;i<GetLoc.length;i++){			//ロケ
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataLoc][3]]	= B100_TextControl.Trim(GetLoc[i]);
					}
					for(int i=0;i<GetItemCD.length;i++){		//商品CD
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataItemCD][3]]	= B100_TextControl.Trim(GetItemCD[i]);
					}
					for(int i=0;i<GetLot.length;i++){			//ロット
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataLot][3]]	= B100_TextControl.Trim(GetLot[i]);
					}
					for(int i=0;i<GetExpDate.length;i++){		//賞味期限
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataExpDate][3]]	= B100_TextControl.TextToDate(GetExpDate[i]);
					}
					for(int i=0;i<GetActualDate.length;i++){	//入荷日
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataActualDate][3]]	= B100_TextControl.TextToDate(GetActualDate[i]);
					}
					for(int i=0;i<GetAfterQty.length;i++){		//調整後在庫
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataAfterQty][3]]	= B100_TextControl.TextToInt(GetAfterQty[i]);
					}
					for(int i=0;i<GetMsg.length;i++){			//調整コメント
						CheckData[i][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataMsg][3]]	= B100_TextControl.Trim(GetMsg[i]);
					}
					
					int TgtCount = 0;
					for(int i01=0;i01<CheckData.length;i01++) {
						boolean CountFg = false;
						for(int i02=0;i02<DefinitionRt.length;i02++) {
							switch((String)DefinitionRt[i02][0]) {
								case "String":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								case "int":
									if((int)0==(int)CheckData[i01][i02]){
									}
									break;
								case "Float":
									if((float)0==(float)CheckData[i01][i02]){
									}
									break;
								case "Date":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								case "DateTime":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								default:
									break;
							}
						}
						if(CountFg) {
							TgtCount = TgtCount+1;
						}
					}
					
					Object[][] InventoryData	= new Object[TgtCount][DefinitionRt.length];
					for(int i01=0;i01<InventoryData.length;i01++) {
						for(int i02=0;i02<DefinitionRt.length;i02++) {
							switch((String)DefinitionRt[i02][0]) {
								case "String":
									InventoryData[i01][i02]	= "";
									break;
								case "int":
									InventoryData[i01][i02]	= (int)0;
									break;
								case "Float":
									InventoryData[i01][i02]	= (float)0;
									break;
								case "Date":
									InventoryData[i01][i02]	= "";
									break;
								case "DateTime":
									InventoryData[i01][i02]	= "";
									break;
								default:
									break;
							}
						}
					}
					
					TgtCount = 0;
					for(int i01=0;i01<CheckData.length;i01++) {
						boolean CountFg = false;
						for(int i02=0;i02<DefinitionRt.length;i02++) {
							switch((String)DefinitionRt[i02][0]) {
								case "String":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								case "int":
									if((int)0==(int)CheckData[i01][i02]){
									}
									break;
								case "Float":
									if((float)0==(float)CheckData[i01][i02]){
									}
									break;
								case "Date":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								case "DateTime":
									if(!"".equals((String)CheckData[i01][i02])){
										CountFg = true;
									}
									break;
								default:
									break;
							}
						}
						if(CountFg) {
							for(int i02=0;i02<DefinitionRt.length;i02++) {
								InventoryData[TgtCount][i02]	= CheckData[i01][i02];
							}
							//倉庫コード空白の場合ログイン中倉庫
							if("".equals((String)InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataWhCd][3]])) {
								InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataWhCd][3]] = A00000_Main.ClWh;
							}
							//荷主コード空白の場合ログイン中荷主
							if("".equals((String)InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataClCd][3]])) {
								InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataClCd][3]] = A00000_Main.ClCd;
							}
							
							//賞味期限空文字の場合デフォルト値セット
							if("".equals((String)InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataExpDate][3]])) {
								InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataExpDate][3]] = B100_DefaultVariable.DefaultExpDate;
							}
							//入荷実績日空文字の場合デフォルト値セット
							if("".equals((String)InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataActualDate][3]])) {
								InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataActualDate][3]] = B100_DefaultVariable.DefaultActualDate;
							}
							//入荷日管理しない場合入荷実績日デフォルト値
							if(B100_DefaultVariable.ActualDateUnControl) {
								InventoryData[TgtCount][(int)DefinitionRt[WT100_Stock_30_Inventory.ColInventoryDataActualDate][3]] = B100_DefaultVariable.DefaultActualDate;
							}
							TgtCount = TgtCount+1;
						}
					}
					
					String GetTgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
					boolean KickFg = false;
					if("".equals(GetTgtLoc)) {
						int option = JOptionPane.showConfirmDialog(null, "棚卸対象ロケが全棚なんだけど‥いいんだよね？\nこのデータにない在庫はゼロ扱いになるよ\n"
								,"更新確認", 
								JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
						KickFg = false;
						if (option == JOptionPane.YES_OPTION){
							KickFg = true;
						}else {
						
						}
					}else {
						KickFg = true;
					}
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
	
						main_fm.setVisible(false);
						main_fm.dispose();
						WT100_Stock_30_Inventory.StockInventory(0,0,InventoryData,GetTgtLoc);
					}
					RenewFg = true;
				}
			}
		});
		
		
		//CSV取込ボタン押下時の挙動
		CsvGetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String MSG = "csvファイル選択";
					String[] file_type = {".csv"};
					String file_type_name = "CSVファイル";
					String Selected = B100_FileSelect.FileSelect(MSG,file_type,file_type_name);
					if(null!=Selected && Selected.toUpperCase().endsWith(".CSV")) {
						String TgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WT100_Stock_33_InventryDataCsvEntry.StockInventryDataCsvEntry(0,0,TgtLoc,Selected);
					}
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン押下時の挙動
		ExcelGetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String MSG = "エクセルファイル選択";
					String[] file_type = {".xlsx"};
					String file_type_name = "エクセルファイル";
					String Selected = B100_FileSelect.FileSelect(MSG,file_type,file_type_name);
					
					if(null!=Selected && Selected.toUpperCase().endsWith(".XLSX")) {
						String TgtLoc	= B100_TextControl.Trim(TB_TgtLoc.getText());
						
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WT100_Stock_32_InventryDataExcelEntry.StockInventryDataExcelEntry(0,0,TgtLoc,Selected);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//一回全消去ボタン
		AllClearBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					DataClear(EntrySet);
					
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
	
	private static void GetDataSet(Object[] EntrySet,String[][] InventoryData) {
		String GetWhCd			= "";		//倉庫コード
		String GetClCd			= "";		//荷主コード
		String GetLoc			= "";		//ロケ
		String GetItemCD		= "";		//商品CD
		String GetLot			= "";		//ロット
		String GetExpDate		= "";		//賞味期限
		String GetActualDate	= "";		//入荷日
		String GetAfterQty		= "";		//調整後在庫
		String GetMsg			= "";		//調整コメント
		
		for(int i=0;i<InventoryData.length;i++) {
			
			GetWhCd			= GetWhCd 		+ B100_TextControl.Trim(InventoryData[i][ColWhCd])			+"\n";		//倉庫コード
			GetClCd			= GetClCd 		+ B100_TextControl.Trim(InventoryData[i][ColClCd])			+"\n";		//荷主コード
			GetLoc			= GetLoc 		+ B100_TextControl.Trim(InventoryData[i][ColLoc])			+"\n";		//ロケ
			GetItemCD		= GetItemCD 	+ B100_TextControl.Trim(InventoryData[i][ColItemCD])		+"\n";		//商品CD
			GetLot			= GetLot 		+ B100_TextControl.Trim(InventoryData[i][ColLot])			+"\n";		//ロット
			GetExpDate		= GetExpDate 	+ B100_TextControl.Trim(InventoryData[i][ColExpDate])		+"\n";		//賞味期限
			GetActualDate	= GetActualDate + B100_TextControl.Trim(InventoryData[i][ColActualDate])	+"\n";		//入荷日
			GetAfterQty		= GetAfterQty 	+ B100_TextControl.Trim(InventoryData[i][ColAfterQty])	+"\n";		//調整後在庫
			GetMsg			= GetMsg 		+ B100_TextControl.Trim(InventoryData[i][ColMsg])			+"\n";		//調整コメント
			
		}
		
		((JTextArea)EntrySet[ColWhCd]).setText(GetWhCd);				//倉庫コード
		((JTextArea)EntrySet[ColClCd]).setText(GetClCd);				//荷主コード
		((JTextArea)EntrySet[ColLoc]).setText(GetLoc);					//ロケ
		((JTextArea)EntrySet[ColItemCD]).setText(GetItemCD);			//商品CD
		((JTextArea)EntrySet[ColLot]).setText(GetLot);					//ロット
		((JTextArea)EntrySet[ColExpDate]).setText(GetExpDate);			//賞味期限
		((JTextArea)EntrySet[ColActualDate]).setText(GetActualDate);	//入荷日
		((JTextArea)EntrySet[ColAfterQty]).setText(GetAfterQty);		//調整後在庫
		((JTextArea)EntrySet[ColMsg]).setText(GetMsg);					//調整コメント
	}
	
	
	private static void DataClear(Object[] EntrySet) {
		((JTextArea)EntrySet[ColWhCd]).setText("");		//倉庫コード
		((JTextArea)EntrySet[ColClCd]).setText("");		//荷主コード
		((JTextArea)EntrySet[ColLoc]).setText("");			//ロケ
		((JTextArea)EntrySet[ColItemCD]).setText("");		//商品CD
		((JTextArea)EntrySet[ColLot]).setText("");			//ロット
		((JTextArea)EntrySet[ColExpDate]).setText("");		//賞味期限
		((JTextArea)EntrySet[ColActualDate]).setText("");	//入荷日
		((JTextArea)EntrySet[ColAfterQty]).setText("");	//調整後在庫
		((JTextArea)EntrySet[ColMsg]).setText("");			//調整コメント
	}
}