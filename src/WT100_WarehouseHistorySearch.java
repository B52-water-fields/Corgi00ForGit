import java.awt.Font;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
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
}