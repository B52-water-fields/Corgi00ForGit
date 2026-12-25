import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_WarehouseHistorySearch{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	public static void WarehouseHistorySearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		String now_Date = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,950,820,"Corgi00在庫履歴検索　WT100_WarehouseHistorySearch","ZK");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00在庫履歴検索.png");
			}
		});
		
		Object[][] DefinitionRt	= Tools100_WarehouseHistory.DefinitionRt();
		Object[] ItemSearchSubFm = WT200_ItemSearchSubFm.ItemSearchSubFm(x,y,A00000_Main.ClWh,A00000_Main.ClCd,"ZK");
		

		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,910,150,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,100,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		
		JLabel LB_SearchClWh	= B100_FrameParts.JLabelSet(	  0, 25,150,20,DefinitionRt[Tools100_WarehouseHistory.ColSearchClWh][5]					+":"	,11,1);
		JLabel LB_SearchClCd	= B100_FrameParts.JLabelSet(	  0, 50,150,20,DefinitionRt[Tools100_WarehouseHistory.ColSearchClCd][5]					+":"	,11,1);
		JLabel LB_TgtDate		= B100_FrameParts.JLabelSet(	  0, 75,150,20,DefinitionRt[Tools100_WarehouseHistory.ColSearchTgtDateStr][5]			+":"	,11,1);
		JLabel LB_SumMode		= B100_FrameParts.JLabelSet(	  0,100,150,20,DefinitionRt[Tools100_WarehouseHistory.ColSearchSumMode][5]				+":"	,11,1);
		
		JLabel LB_TgtItem		= B100_FrameParts.JLabelSet(	 480, 25,150,20,DefinitionRt[Tools100_WarehouseHistory.ColSearchTgtItemCd][5]			+":"	,11,1);
		
		
		final JComboBox TB_SearchClWh			= B100_FrameParts.JComboBoxSet(				150, 25,250,20,B100_DefaultVariable.SearchWhList[0],11);		//担当倉庫
		final JComboBox TB_SearchClCd			= B100_FrameParts.JComboBoxSet(				150, 50,250,20,B100_DefaultVariable.SearchClList[0],11);		//荷主CD
		final JFormattedTextField TB_TgtDateStr	= B100_FrameParts.JFormattedTextFieldSet(	150, 75, 70,20,now_Date	,11,0,"YYYY/MM/DD");					//検索範囲開始
		final JFormattedTextField TB_TgtDateEnd	= B100_FrameParts.JFormattedTextFieldSet(	290, 75, 70,20,now_Date	,11,0,"YYYY/MM/DD");					//検索範囲終了
		final JComboBox TB_SumMode				= B100_FrameParts.JComboBoxSet(				150,100,250,20,Tools100_WarehouseHistory.SumMode[0],11);		//集計区分
		
		final JTextField TB_TgtItem				= B100_FrameParts.JTextFieldSet(				630, 25,100,20,"",11,0);
		
		JLabel LB2_SearchClWh	= B100_FrameParts.JLabelSet(	400, 25, 80,20,""	,11,1);
		JLabel LB2_SearchClCd	= B100_FrameParts.JLabelSet(	400, 50, 80,20,""	,11,1);
		JLabel LB2_TgtDate		= B100_FrameParts.JLabelSet(	260, 75, 30,20,B100_DefaultVariable.SearchFromTo		,11,2);
		JLabel LB2_SumMode		= B100_FrameParts.JLabelSet(	400,100, 80,20,""	,11,1);
		
		JLabel LB2_TgtItem		= B100_FrameParts.JLabelSet(	730, 25, 80,20,B100_DefaultVariable.SearchExact		,11,0);
		
		//条件クリアボタン
		JButton SearchCrearBtn 	= B100_FrameParts.BtnSet(		630, 75,100,20,"条件クリア",10);
		PN_Search.add(SearchCrearBtn);
		
		//検索ボタン
		JButton SearchBtn 	= B100_FrameParts.BtnSet(			630,125,100,20,"検索",10);
		PN_Search.add(SearchBtn);
		
		//商品検索ボタン
		JButton ItemSearchBtn 	= B100_FrameParts.BtnSet(		630, 50,100,20,"商品検索",10);
		PN_Search.add(ItemSearchBtn);
		
		//検索範囲進む戻るボタン
		JButton SearchTgtDateStrAfterBtn		= B100_FrameParts.BtnSet(220, 75, 40,10,"▲",6);
		JButton SearchTgtDateStrBeforeBtn		= B100_FrameParts.BtnSet(220, 85, 40,10,"▼",6);
		JButton SearchTgtDateEndAfterBtn		= B100_FrameParts.BtnSet(360, 75, 40,10,"▲",6);
		JButton SearchTgtDateEndBeforeBtn		= B100_FrameParts.BtnSet(360, 85, 40,10,"▼",6);
		PN_Search.add(SearchTgtDateStrAfterBtn);
		PN_Search.add(SearchTgtDateStrBeforeBtn);
		PN_Search.add(SearchTgtDateEndAfterBtn);
		PN_Search.add(SearchTgtDateEndBeforeBtn);
		
		//検索範囲進む戻るボタン押下事の挙動
		SearchTgtDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_TgtDateStr);
			}
		});
		SearchTgtDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_TgtDateStr);
			}
		});
		SearchTgtDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_TgtDateEnd);
			}
		});
		SearchTgtDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_TgtDateEnd);
			}
		});
		
		//現在ログイン中の荷主情報選択済みにする
		TB_SearchClWh.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1]		,A00000_Main.ClWh,true));			//ヘッダ担当倉庫
		TB_SearchClCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1]		,A00000_Main.ClCd,true));			//ヘッダ荷主CD
		
		TB_SearchClWh.setEnabled(false);
		TB_SearchClCd.setEnabled(false);
		
		PN_Search.add(LB_SearchClWh);
		PN_Search.add(LB_SearchClCd);
		PN_Search.add(LB_TgtDate);
		PN_Search.add(LB_SumMode);
		PN_Search.add(LB_TgtItem);
		
		PN_Search.add(TB_SearchClWh);
		PN_Search.add(TB_SearchClCd);
		PN_Search.add(TB_TgtDateStr);
		PN_Search.add(TB_TgtDateEnd);
		PN_Search.add(TB_SumMode);
		PN_Search.add(TB_TgtItem);
		
		PN_Search.add(LB2_SearchClWh);
		PN_Search.add(LB2_SearchClCd);
		PN_Search.add(LB2_TgtDate);
		PN_Search.add(LB2_SumMode);
		PN_Search.add(LB2_TgtItem);
		
		main_fm.add(PN_Search);
		
		Object[][] RtWarehouseHistory = Tools100_WarehouseHistory.RtWarehouseHistory();
		
		String[] columnNames01 = new String[RtWarehouseHistory.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtWarehouseHistory.length;i++) {
			columnNames01[1+(int)RtWarehouseHistory[i][1]] = ""+RtWarehouseHistory[i][3];
		}
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;

		final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
		
		final JTable tb01 = new JTable(MainFmTableModel);
		tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb01.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtWarehouseHistory.length;i++) {
			if("int".equals((String)RtWarehouseHistory[i][2])||"float".equals((String)RtWarehouseHistory[i][2])) {
				column = columnModel01.getColumn(1+(int)RtWarehouseHistory[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtWarehouseHistory[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,200,910,465,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(		 10,740,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(		130,740,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		//履歴Excel出力ボタン
		JButton MsExcelBtn = B100_FrameParts.BtnSet(	250,740,100,20,"履歴Excel出力",9);
		main_fm.add(MsExcelBtn);
		
		RenewFg = true;
		main_fm.setVisible(true);
		
		//商品検索ボタン押下時の挙動
		ItemSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					((JFrame)ItemSearchSubFm[WT200_ItemSearchSubFm.RtJFrame]).setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//商品検索画面ENTRYボタン押下時の挙動
		((JButton)ItemSearchSubFm[WT200_ItemSearchSubFm.EntryBtn]).addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String SetItemCd = "";
					int RowCount = ((DefaultTableModel)ItemSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getRowCount();
					for(int i=0;i<RowCount;i++) {
						if((boolean)((DefaultTableModel)ItemSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, 0)) {
							SetItemCd = (String)((DefaultTableModel)ItemSearchSubFm[WT200_ItemSearchSubFm.RtDefaultTableModel]).getValueAt(i, M100_ItemMstRt.ColItemCd+1);
						}
					}
					TB_TgtItem.setText(SetItemCd);
					
					((JFrame)ItemSearchSubFm[WT200_ItemSearchSubFm.RtJFrame]).setVisible(false);
					RenewFg = true;
				}
			}
		});
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					
					String now_Date = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
					String GetSearchClWh	= B100_TextControl.Trim(B100_DefaultVariable.SearchWhList[1][TB_SearchClWh.getSelectedIndex()]);		//担当倉庫
					String GetSearchClCd	= B100_TextControl.Trim(B100_DefaultVariable.SearchClList[1][TB_SearchClCd.getSelectedIndex()]);		//荷主CD
					String GetTgtDateStr	= B100_TextControl.Trim(TB_TgtDateStr.getText());					//検索範囲開始
					String GetTgtDateEnd	= B100_TextControl.Trim(TB_TgtDateEnd.getText());					//検索範囲終了
					String GetSumMode		= B100_TextControl.Trim(Tools100_WarehouseHistory.SumMode[1][TB_SumMode.getSelectedIndex()]);			//集計区分
					String GetTgtItem		= B100_TextControl.Trim(TB_TgtItem.getText());
					
					if("".equals(GetTgtDateStr)) {TB_TgtDateStr.setText(now_Date);	GetTgtDateStr = now_Date;}
					if("".equals(GetTgtDateEnd)) {TB_TgtDateEnd.setText(now_Date);	GetTgtDateEnd = now_Date;}
					
					Object[][] WarehouseHistory	= Tools100_WarehouseHistory.WarehouseHistory(GetSearchClWh,GetSearchClCd,GetTgtDateStr,GetTgtDateEnd,GetSumMode,GetTgtItem);
					
					for(int i=0;i<WarehouseHistory.length;i++) {
						Object[] SetOb = new Object[WarehouseHistory[i].length+1];
						SetOb[0]	= false;
						for(int i01=0;i01<WarehouseHistory[i].length;i01++) {
							SetOb[1+i01]	= WarehouseHistory[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					
					if(0<WarehouseHistory.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					RenewFg = true;
				}
			}
		});
		
		//条件クリアボタン押下時の挙動
		SearchCrearBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String now_Date = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[0];
					TB_SearchClWh.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1]		,A00000_Main.ClWh,true));
					TB_SearchClCd.setSelectedIndex(		B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1]		,A00000_Main.ClCd,true));
					TB_TgtDateStr.setText(now_Date);
					TB_TgtDateEnd.setText(now_Date);
					TB_SumMode.setSelectedIndex(0);
					TB_TgtItem.setText("");
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		MainFmTableModel.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tb01.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							MainFmTableModel.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String StrDate = "";
					String EndDate = "";
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						StrDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMinTgtDate+1);
						EndDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMaxTgtDate+1);
					}
					StrDate = StrDate.replace("/", "");
					EndDate = EndDate.replace("/", "");
					B100_TableControl.TableOutPutCsv("出力先選択","在庫履歴結果"+StrDate+"～"+EndDate,tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String StrDate = "";
					String EndDate = "";
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						StrDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMinTgtDate+1);
						EndDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMaxTgtDate+1);
					}
					StrDate = StrDate.replace("/", "");
					EndDate = EndDate.replace("/", "");
					B100_TableControl.TableOutPutExcel("出力先選択","在庫履歴結果"+StrDate+"～"+EndDate,tb01);
					RenewFg = true;
				}
			}
		});
		
		//履歴Excel出力ボタン押下時の挙動
		MsExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String StrDate = "";
					String EndDate = "";
					ArrayList<String> TgtItem = new ArrayList<String>();
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						StrDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMinTgtDate+1);
						EndDate=""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColMaxTgtDate+1);
						TgtItem.add(""+MainFmTableModel.getValueAt(i, Tools100_WarehouseHistory.ColItemCd+1));
					}
					
					if("".equals(StrDate)||"".equals(EndDate)) {
						JOptionPane.showMessageDialog(null, "出力対象範囲が取得できぬ");
					}else {
						String Selected = B100_FolderSelect.FolderSelect("出力先選択");
						if(null!=Selected) {
							String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
							String FileName = NowDTM+"在庫履歴結果"+StrDate.replace("/", "")+"～"+EndDate.replace("/", "")+".xlsx";
							String ArrivalSheet_name 		= "入荷実績";
							String ShipPlovisionSheet_name 	= "出荷実績";
							String AdjustSheet_name 		= "調整実績";
							
							String FP = Selected+"\\"+FileName;
							
							Object[][] ArrivalMsRt		= ArrivalMsRt(StrDate,EndDate,TgtItem);
							Object[][] ShipPlovisionRt	= ShipPlovisionRt(StrDate,EndDate,TgtItem);
							Object[][] AdjustRt			= AdjustRt(StrDate,EndDate,TgtItem);
							
							
							Object[][] RtArrivalMsRt		= T100_ArrivalMsRt.RtArrivalMsRt();
							Object[][] RtShipPlovisionRt	= T100_ShipPlovisionRt.RtShipPlovisionRt();
							Object[][] RtAdjustRt			= T100_StockAdjustRt.RtAdjustRt();
							
							String[][] OutDataArrivalMsRt		= new String[1+ArrivalMsRt.length][RtArrivalMsRt.length];
							String[][] OutDataShipPlovisionRt	= new String[1+ShipPlovisionRt.length][RtShipPlovisionRt.length];
							String[][] OutDataAdjustRt			= new String[1+AdjustRt.length][RtAdjustRt.length];
							
							//ヘッダ部
							for(int i=0;i<RtArrivalMsRt.length;i++){
								OutDataArrivalMsRt[0][i]		= (String)RtArrivalMsRt[i][3];
							}
							for(int i=0;i<RtShipPlovisionRt.length;i++){
								OutDataShipPlovisionRt[0][i]	= (String)RtShipPlovisionRt[i][3];
							}
							for(int i=0;i<RtAdjustRt.length;i++){
								OutDataAdjustRt[0][i]			= (String)RtAdjustRt[i][3];
							}
							//データ部
							for(int i=0;i<ArrivalMsRt.length;i++){
								for(int i01=0;i01<ArrivalMsRt[i].length;i01++){
									OutDataArrivalMsRt[i+1][i01]	= (""+ArrivalMsRt[i][i01]).replace(",", "").replace("\n", "")+"";;
								}
							}
							for(int i=0;i<ShipPlovisionRt.length;i++){
								for(int i01=0;i01<ShipPlovisionRt[i].length;i01++){
									OutDataShipPlovisionRt[i+1][i01]	= (""+ShipPlovisionRt[i][i01]).replace(",", "").replace("\n", "")+"";;
								}
							}
							for(int i=0;i<AdjustRt.length;i++){
								for(int i01=0;i01<AdjustRt[i].length;i01++){
									OutDataAdjustRt[i+1][i01]	= (""+AdjustRt[i][i01]).replace(",", "").replace("\n", "")+"";;
								}
							}
							
							B100_ExcelControl.EXCELL_DATA_SET(FP,ArrivalSheet_name		,OutDataArrivalMsRt 	,0,0);
							B100_ExcelControl.EXCELL_DATA_SET(FP,ShipPlovisionSheet_name	,OutDataShipPlovisionRt ,0,0);
							B100_ExcelControl.EXCELL_DATA_SET(FP,AdjustSheet_name			,OutDataAdjustRt 		,0,0);
							
							//ファイル開く
							File file = new File(FP);
							Desktop desktop = Desktop.getDesktop();
							try {
								desktop.open(file);
							} catch (IOException e1) {
								e1.printStackTrace();
							}
						}
					}
					
					RenewFg = true;
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				((JFrame)ItemSearchSubFm[WT200_ItemSearchSubFm.RtJFrame]).setVisible(false);
				((JFrame)ItemSearchSubFm[WT200_ItemSearchSubFm.RtJFrame]).dispose();
				
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				A00001_WorkMain.WorkMain(0,0);
			}
		});
	}
	
	private static Object[][] ArrivalMsRt(String StrDate,String EndDate,ArrayList<String> TgtItem){
		ArrayList<String> SearchClWh			= new ArrayList<String>();		//担当倉庫
		ArrayList<String> SearchClCd			= new ArrayList<String>();		//荷主CD
		ArrayList<String> SearchClGpCD			= new ArrayList<String>();		//ヘッダ荷主グループCD
		ArrayList<String> SearchArrNo			= new ArrayList<String>();		//入荷予定NO
		ArrayList<Integer> SearchArrCountMin	= new ArrayList<Integer>();		//入荷予定枝番最小
		ArrayList<Integer> SearchArrCountMax	= new ArrayList<Integer>();		//入荷予定枝番最大
		ArrayList<String> SearchClArrNo			= new ArrayList<String>();		//荷主予定番号
		ArrayList<String> SearchPlanDateMin		= new ArrayList<String>();		//入荷予定日最小
		ArrayList<String> SearchPlanDateMax		= new ArrayList<String>();		//入荷予定日最大
		ArrayList<String> SearchActualDateMin	= new ArrayList<String>();		//入荷実績日最小
		ArrayList<String> SearchActualDateMax	= new ArrayList<String>();		//入荷実績日最大
		ArrayList<String> SearchSpCd			= new ArrayList<String>();		//仕入先CD
		ArrayList<String> SearchCom				= new ArrayList<String>();		//コメント
		ArrayList<String> SearchEntryDateMin	= new ArrayList<String>();		//登録日最小
		ArrayList<String> SearchEntryDateMax	= new ArrayList<String>();		//登録日最大
		ArrayList<String> SearchUpdateDateMin	= new ArrayList<String>();		//更新日最小
		ArrayList<String> SearchUpdateDateMax	= new ArrayList<String>();		//更新日最大
		ArrayList<String> SearchEntryUser		= new ArrayList<String>();		//登録者
		ArrayList<String> SearchUpdateUser		= new ArrayList<String>();		//更新者
		
		//明細WW0013ArrivalMs由来
		ArrayList<String> SearchItemCd			= TgtItem;		//商品コード
		ArrayList<String> SearchClItemCd		= new ArrayList<String>();		//荷主商品コード
		ArrayList<String> SearchItemName		= new ArrayList<String>();		//商品名
		ArrayList<String> SearchLot				= new ArrayList<String>();		//ロット
		ArrayList<String> SearchExpDateMin		= new ArrayList<String>();		//消費期限最小
		ArrayList<String> SearchExpDateMax		= new ArrayList<String>();		//消費期限最大
		boolean AllSearch	= false;
		
		SearchActualDateMin.add(StrDate);
		SearchActualDateMax.add(EndDate);
		
		Object[][] ArrivalMsRt	= T100_ArrivalMsRt.ArrivalMsRt(
				SearchClWh,				//担当倉庫
				SearchClCd,				//荷主CD
				SearchClGpCD,			//ヘッダ荷主グループCD
				SearchArrNo,			//入荷予定NO
				SearchArrCountMin,		//入荷予定枝番最小
				SearchArrCountMax,		//入荷予定枝番最大
				SearchClArrNo,			//荷主予定番号
				SearchPlanDateMin,		//入荷予定日最小
				SearchPlanDateMax,		//入荷予定日最大
				SearchActualDateMin,	//入荷実績日最小
				SearchActualDateMax,	//入荷実績日最大
				SearchSpCd,				//仕入先CD
				SearchCom,				//コメント
				SearchEntryDateMin,		//登録日最小
				SearchEntryDateMax,		//登録日最大
				SearchUpdateDateMin,	//更新日最小
				SearchUpdateDateMax,	//更新日最大
				SearchEntryUser,		//登録者
				SearchUpdateUser,		//更新者
				
				//明細WW0013ArrivalMs由来
				SearchItemCd,			//商品コード
				SearchClItemCd,			//荷主商品コード
				SearchItemName,			//商品名
				SearchLot,				//ロット
				SearchExpDateMin,		//消費期限最小
				SearchExpDateMax,		//消費期限最大
				AllSearch);
		return ArrivalMsRt;
	}
	
	private static Object[][] AdjustRt(String StrDate,String EndDate,ArrayList<String> TgtItem){
		ArrayList<String>  SearchClCd				= new ArrayList<String>();
		ArrayList<String>  SearchWhCd				= new ArrayList<String>();
		ArrayList<String>  SearchClGpCD				= new ArrayList<String>();
		ArrayList<String>  SearchAdjustNo			= new ArrayList<String>();
		ArrayList<String>  SearchAdjustReasonCd		= new ArrayList<String>();
		ArrayList<String>  SearchAdjustReasonName	= new ArrayList<String>();
		ArrayList<String>  SearchAdjustdateMin		= new ArrayList<String>();
		ArrayList<String>  SearchAdjustdateMax		= new ArrayList<String>();
		ArrayList<String>  SearchLoc				= new ArrayList<String>();
		ArrayList<Integer> SearchType				= new ArrayList<Integer>();
		ArrayList<String>  SearchItemCd				= TgtItem;
		ArrayList<String>  SearchItemName			= new ArrayList<String>();
		ArrayList<String>  SearchLot				= new ArrayList<String>();
		ArrayList<String>  SearchExpDateMin			= new ArrayList<String>();
		ArrayList<String>  SearchExpDateMax			= new ArrayList<String>();
		ArrayList<String>  SearchActualDateMin		= new ArrayList<String>();
		ArrayList<String>  SearchActualDateMax		= new ArrayList<String>();
		ArrayList<Integer> SearchAdjustQtyMin		= new ArrayList<Integer>();
		ArrayList<Integer> SearchAdjustQtyMax		= new ArrayList<Integer>();
		ArrayList<String>  SearchAdjustCom			= new ArrayList<String>();
		boolean LocExactMatch 	= false;
		boolean AllSearch 		= false;
		
		SearchAdjustdateMin.add(StrDate);
		SearchAdjustdateMax.add(EndDate);
		
		Object[][] AdjustRt = T100_StockAdjustRt.AdjustRt(
				SearchClCd,					//荷主コード
				SearchWhCd,					//倉庫コード
				SearchClGpCD,				//荷主グループCD
				SearchAdjustNo,				//調整番号
				SearchAdjustReasonCd,		//調整理由コード
				SearchAdjustReasonName,		//調整理由名
				SearchAdjustdateMin,		//調整日最小
				SearchAdjustdateMax,		//調整日最大
				SearchLoc,					//調整元ロケ
				SearchType,					//ロケタイプ
				SearchItemCd,				//調整元商品CD
				SearchItemName,				//調整元商品名
				SearchLot,	 				//調整元ロット
				SearchExpDateMin,			//調整元賞味期限最小
				SearchExpDateMax,			//調整元賞味期限最大
				SearchActualDateMin,		//調整元入荷日最小
				SearchActualDateMax,		//調整元入荷日最大
				SearchAdjustQtyMin,			//調整数最小
				SearchAdjustQtyMax,			//調整数最大
				SearchAdjustCom,			//調整理由コメント
				LocExactMatch,				//ロケーション完全一致
				AllSearch);
		
		return AdjustRt;
	}
	
	private static Object[][] ShipPlovisionRt(String StrDate,String EndDate,ArrayList<String> TgtItem){
		ArrayList<String> Searchcl_cd				= new ArrayList<String>();			//荷主コード
		ArrayList<String> SearchInvoiceWHCD			= new ArrayList<String>();			//倉庫コード
		ArrayList<String> SearchOkuriNo				= new ArrayList<String>();			//送り状番号
		ArrayList<Integer> SearchMsNoMin			= new ArrayList<Integer>();			//明細番号
		ArrayList<Integer> SearchSeqMin				= new ArrayList<Integer>();			//引当枝番
		ArrayList<Integer> SearchMsNoMax			= new ArrayList<Integer>();			//明細番号
		ArrayList<Integer> SearchSeqMax				= new ArrayList<Integer>();			//引当枝番
		ArrayList<String> SearchOrderItemCd			= new ArrayList<String>();			//商品コード
		ArrayList<String> SearchOrderItemName		= new ArrayList<String>();			//商品表記名
		ArrayList<String> SearchOrderLot			= new ArrayList<String>();			//受注ロット指定
		ArrayList<String> SearchOrderExpDateStr		= new ArrayList<String>();			//受注賞味期限指定
		ArrayList<String> SearchOrderExpDateEnd		= new ArrayList<String>();			//受注賞味期限指定
		ArrayList<Integer> SearchOrderQtyMin		= new ArrayList<Integer>();			//受注個数
		ArrayList<Integer> SearchOrderQtyMax		= new ArrayList<Integer>();			//受注個数
		ArrayList<String> SearchShipWhCd			= new ArrayList<String>();			//出荷倉庫コード
		ArrayList<String> SearchShipLoc				= new ArrayList<String>();			//ロケーション
		ArrayList<String> SearchShipItemCd			= TgtItem;							//商品コード
		ArrayList<String> SearchShipLot				= new ArrayList<String>();			//ロット
		ArrayList<String> SearchShipExpdateStr		= new ArrayList<String>();			//消費期限
		ArrayList<String> SearchShipActualDateStr	= new ArrayList<String>();			//入荷実績日
		ArrayList<String> SearchShipExpdateEnd		= new ArrayList<String>();			//消費期限
		ArrayList<String> SearchShipActualDateEnd	= new ArrayList<String>();			//入荷実績日
		ArrayList<String> SearchShipQtyMin			= new ArrayList<String>();			//引当数量
		ArrayList<String> SearchShipQtyMax			= new ArrayList<String>();			//引当数量
		ArrayList<Integer> SearchFixFg				= new ArrayList<Integer>();			//引落済フラグ
		ArrayList<Integer> SearchPackingType		= new ArrayList<Integer>();			//荷姿タイプ
		ArrayList<Integer> SearchPackingQtyMin		= new ArrayList<Integer>();			//荷姿数量
		ArrayList<Integer> SearchPackingQtyMax		= new ArrayList<Integer>();			//荷姿数量
		ArrayList<Integer> SearchBRShipQtyMin		= new ArrayList<Integer>();			//バラ数量
		ArrayList<Integer> SearchCTShipQtyMin		= new ArrayList<Integer>();			//カートン数量
		ArrayList<Integer> SearchCSShipQtyMin		= new ArrayList<Integer>();			//ケース数量
		ArrayList<Integer> SearchPLShipQtyMin		= new ArrayList<Integer>();			//パレット数量
		ArrayList<Integer> SearchBRShipQtyMax		= new ArrayList<Integer>();			//バラ数量
		ArrayList<Integer> SearchCTShipQtyMax		= new ArrayList<Integer>();			//カートン数量
		ArrayList<Integer> SearchCSShipQtyMax		= new ArrayList<Integer>();			//ケース数量
		ArrayList<Integer> SearchPLShipQtyMax		= new ArrayList<Integer>();			//パレット数量
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();			//登録日時
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();			//更新日時
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();			//登録日時
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();			//更新日時
		ArrayList<String> SearchEntryUser			= new ArrayList<String>();			//登録者
		ArrayList<String> SearchUpdateUser			= new ArrayList<String>();			//更新者
			
		ArrayList<String> SearchClDeliNo			= new ArrayList<String>();			//荷主管理番号
		ArrayList<String> SearchPlanDateStr			= new ArrayList<String>();			//出荷予定日
		ArrayList<String> SearchShipDateStr			= new ArrayList<String>();			//出荷実績日
		ArrayList<String> SearchPlanDateEnd			= new ArrayList<String>();			//出荷予定日
		ArrayList<String> SearchShipDateEnd			= new ArrayList<String>();			//出荷実績日
			
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();			//荷届先コード
		ArrayList<String> SearchClDeliCd			= new ArrayList<String>();			//荷主荷届先コード
		ArrayList<String> SearchDeliDepartmentCd	= new ArrayList<String>();			//部署CD
		ArrayList<String> SearchDeliName			= new ArrayList<String>();			//荷届先名
		ArrayList<String> SearchDeliPost			= new ArrayList<String>();			//荷届先郵便番号
		ArrayList<String> SearchDeliAdd				= new ArrayList<String>();			//荷届先住所
		ArrayList<String> SearchDeliTel				= new ArrayList<String>();			//荷届先TEL
		ArrayList<String> SearchDeliFax				= new ArrayList<String>();			//荷届先FAX
		ArrayList<String> SearchDeliMail			= new ArrayList<String>();			//荷届先MAIL
		ArrayList<String> SearchDeliMunicCd			= new ArrayList<String>();			//荷届先市区町村CD
			 
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();			//荷主グループCD
		ArrayList<String> SearchClCd				= new ArrayList<String>();			//荷主CD
		ArrayList<String> SearchPickupWhCd			= new ArrayList<String>();			//集荷倉庫CD
		ArrayList<String> SearchPurposeFG			= new ArrayList<String>();			//目的フラグ
		ArrayList<String> SearchSPPlanDateStr		= new ArrayList<String>();			//着日指定
		ArrayList<String> SearchSPDateStr			= new ArrayList<String>();			//着日実績
		ArrayList<String> SearchSPPlanDateEnd		= new ArrayList<String>();			//着日指定
		ArrayList<String> SearchSPDateEnd			= new ArrayList<String>();			//着日実績

		ArrayList<String> SearchCategoryCd			= new ArrayList<String>();			//商品カテゴリCD
		ArrayList<String> SearchCategoryName		= new ArrayList<String>();			//商品カテゴリ名
		ArrayList<String> SearchItemColorCd			= new ArrayList<String>();			//商品カラーコード
		ArrayList<String> SearchItemColorName		= new ArrayList<String>();			//商品カラー名
		ArrayList<String> SearchItemSizeCd			= new ArrayList<String>();			//商品サイズコード
		ArrayList<String> SearchItemSizeName		= new ArrayList<String>();			//商品サイズ名
		ArrayList<String> SearchWmsShipDatStr		= new ArrayList<String>();			//倉庫出荷日開始
		ArrayList<String> SearchWmsShipDatEnd		= new ArrayList<String>();			//倉庫出荷日終了
		boolean AllSearch = false;
		
		SearchFixFg.add(1);
		SearchWmsShipDatStr.add(StrDate);
		SearchWmsShipDatEnd.add(EndDate);
		
		Object[][] ShipPlovisionRt	= T100_ShipPlovisionRt.ShipPlovisionRt(
							 Searchcl_cd				//荷主コード
							,SearchInvoiceWHCD			//倉庫コード
							,SearchOkuriNo				//送り状番号
							,SearchMsNoMin				//明細番号
							,SearchSeqMin				//引当枝番
							,SearchMsNoMax				//明細番号
							,SearchSeqMax				//引当枝番
							,SearchOrderItemCd			//商品コード
							,SearchOrderItemName			//商品表記名
							,SearchOrderLot				//受注ロット指定
							,SearchOrderExpDateStr		//受注賞味期限指定
							,SearchOrderExpDateEnd		//受注賞味期限指定
							,SearchOrderQtyMin			//受注個数
							,SearchOrderQtyMax			//受注個数
							,SearchShipWhCd				//出荷倉庫コード
							,SearchShipLoc				//ロケーション
							,SearchShipItemCd			//商品コード
							,SearchShipLot				//ロット
							,SearchShipExpdateStr		//消費期限
							,SearchShipActualDateStr	//入荷実績日
							,SearchShipExpdateEnd		//消費期限
							,SearchShipActualDateEnd	//入荷実績日
							,SearchShipQtyMin			//引当数量
							,SearchShipQtyMax			//引当数量
							,SearchFixFg				//引落済フラグ
							,SearchPackingType			//荷姿タイプ
							,SearchPackingQtyMin		//荷姿数量
							,SearchPackingQtyMax		//荷姿数量
							,SearchBRShipQtyMin			//バラ数量
							,SearchCTShipQtyMin			//カートン数量
							,SearchCSShipQtyMin			//ケース数量
							,SearchPLShipQtyMin			//パレット数量
							,SearchBRShipQtyMax			//バラ数量
							,SearchCTShipQtyMax			//カートン数量
							,SearchCSShipQtyMax			//ケース数量
							,SearchPLShipQtyMax			//パレット数量
							,SearchEntryDateStr			//登録日時
							,SearchUpdateDateStr		//更新日時
							,SearchEntryDateEnd			//登録日時
							,SearchUpdateDateEnd		//更新日時
							,SearchEntryUser			//登録者
							,SearchUpdateUser			//更新者
								
							,SearchClDeliNo				//荷主管理番号
							,SearchPlanDateStr			//出荷予定日
							,SearchShipDateStr			//出荷実績日
							,SearchPlanDateEnd			//出荷予定日
							,SearchShipDateEnd			//出荷実績日
								
							,SearchDeliCd				//荷届先コード
							,SearchClDeliCd				//荷主荷届先コード
							,SearchDeliDepartmentCd		//部署CD
							,SearchDeliName				//荷届先名
							,SearchDeliPost				//荷届先郵便番号
							,SearchDeliAdd				//荷届先住所
							,SearchDeliTel				//荷届先TEL
							,SearchDeliFax				//荷届先FAX
							,SearchDeliMail				//荷届先MAIL
							,SearchDeliMunicCd			//荷届先市区町村CD
								 
							,SearchClGpCD				//荷主グループCD
							,SearchClCd					//荷主CD
							,SearchPickupWhCd			//集荷倉庫CD
							,SearchPurposeFG			//目的フラグ
							,SearchSPPlanDateStr		//着日指定
							,SearchSPDateStr			//着日実績
							,SearchSPPlanDateEnd		//着日指定
							,SearchSPDateEnd			//着日実績

							,SearchCategoryCd			//商品カテゴリCD
							,SearchCategoryName			//商品カテゴリ名
							,SearchItemColorCd			//商品カラーコード
							,SearchItemColorName		//商品カラー名
							,SearchItemSizeCd			//商品サイズコード
							,SearchItemSizeName			//商品サイズ名
							,SearchWmsShipDatStr		//倉庫出荷日開始
							,SearchWmsShipDatEnd		//倉庫出荷日終了
							,AllSearch
							);
		return ShipPlovisionRt;
	}
}