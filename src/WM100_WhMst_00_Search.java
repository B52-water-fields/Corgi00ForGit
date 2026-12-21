import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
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

public class WM100_WhMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void WhMstSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,780,750,"Corgi00倉庫（事業所）検索　WM100_WhMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00倉庫（事業所）検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,740,150,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		Object[][] DefinitionRt	= M100_WhMstRt.DefinitionRt();
		
		//検索条件
		JLabel LB_SearchWHCD  = B100_FrameParts.JLabelSet(		  0, 25,100,20,DefinitionRt[M100_WhMstRt.ColSearchWHCD][5]	+ ":"	,11,1);
		JLabel LB_SearchWHName  = B100_FrameParts.JLabelSet(	  0, 50,100,20,DefinitionRt[M100_WhMstRt.ColSearchWHName][5]	+ ":"	,11,1);
		JLabel LB_SearchPost  = B100_FrameParts.JLabelSet(		  0, 75,100,20,DefinitionRt[M100_WhMstRt.ColSearchPost][5]	+ ":"	,11,1);
		JLabel LB_SearchAdd  = B100_FrameParts.JLabelSet(		  0,100,100,20,DefinitionRt[M100_WhMstRt.ColSearchAdd][5]		+ ":"	,11,1);
		JLabel LB_SearchCom  = B100_FrameParts.JLabelSet(		  0,125,100,20,DefinitionRt[M100_WhMstRt.ColSearchCom][5]		+ ":"	,11,1);
		
		JLabel LB_SearchTel  = B100_FrameParts.JLabelSet(		350, 25,100,20,DefinitionRt[M100_WhMstRt.ColSearchTel][5]		+ ":"	,11,1);
		JLabel LB_SearchFax  = B100_FrameParts.JLabelSet(		350, 50,100,20,DefinitionRt[M100_WhMstRt.ColSearchFax][5]		+ ":"	,11,1);
		JLabel LB_SearchMail  = B100_FrameParts.JLabelSet(		350, 75,100,20,DefinitionRt[M100_WhMstRt.ColSearchMail][5]	+ ":"	,11,1);		
		JLabel LB_SearchPTMSCD  = B100_FrameParts.JLabelSet(	350,100,100,20,DefinitionRt[M100_WhMstRt.ColSearchPTMSCD][5]	+ ":"	,11,1);
		
		final JTextField TB_SearchWHCD  = B100_FrameParts.JTextFieldSet(		100, 25,100,20,"",11,0);
		final JTextField TB_SearchWHName  = B100_FrameParts.JTextFieldSet(	100, 50,150,20,"",11,0);
		final JTextField TB_SearchPost  = B100_FrameParts.JTextFieldSet(		100, 75,100,20,"",11,0);
		final JTextField TB_SearchAdd  = B100_FrameParts.JTextFieldSet(		100,100,150,20,"",11,0);
		final JTextField TB_SearchCom  = B100_FrameParts.JTextFieldSet(		100,125,150,20,"",11,0);
		
		final JTextField TB_SearchTel  = B100_FrameParts.JTextFieldSet(		450, 25,100,20,"",11,0);
		final JTextField TB_SearchFax  = B100_FrameParts.JTextFieldSet(		450, 50,100,20,"",11,0);
		final JTextField TB_SearchMail  = B100_FrameParts.JTextFieldSet(		450, 75,100,20,"",11,0);		
		final JTextField TB_SearchPTMSCD  = B100_FrameParts.JTextFieldSet(	450,100,100,20,"",11,0);
		
		JLabel LB2_SearchWHCD  = B100_FrameParts.JLabelSet(	200, 25,100,20,B100_DefaultVariable.SearchExact   ,11,0);
		JLabel LB2_SearchWHName  = B100_FrameParts.JLabelSet(	250, 50,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
		JLabel LB2_SearchPost  = B100_FrameParts.JLabelSet(	200, 75,100,20,B100_DefaultVariable.SearchPrefix ,11,0);
		JLabel LB2_SearchAdd  = B100_FrameParts.JLabelSet(		250,100,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
		JLabel LB2_SearchCom  = B100_FrameParts.JLabelSet(		250,125,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
				
		JLabel LB2_SearchTel  = B100_FrameParts.JLabelSet(		550, 25,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
		JLabel LB2_SearchFax  = B100_FrameParts.JLabelSet(		550, 50,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
		JLabel LB2_SearchMail  = B100_FrameParts.JLabelSet(	550, 75,100,20,B100_DefaultVariable.SearchPartial   ,11,0);
		JLabel LB2_SearchPTMSCD  = B100_FrameParts.JLabelSet(	550,100,100,20,B100_DefaultVariable.SearchExact   ,11,0);
		
		PN_Search.add(LB_SearchWHCD);
		PN_Search.add(LB_SearchWHName);
		PN_Search.add(LB_SearchPost);
		PN_Search.add(LB_SearchAdd);
		PN_Search.add(LB_SearchCom);
		
		PN_Search.add(LB_SearchTel);
		PN_Search.add(LB_SearchFax);
		PN_Search.add(LB_SearchMail);		
		PN_Search.add(LB_SearchPTMSCD);
		
		PN_Search.add(TB_SearchWHCD);
		PN_Search.add(TB_SearchWHName);
		PN_Search.add(TB_SearchPost);
		PN_Search.add(TB_SearchAdd);
		PN_Search.add(TB_SearchCom);
		
		PN_Search.add(TB_SearchTel);
		PN_Search.add(TB_SearchFax);
		PN_Search.add(TB_SearchMail);		
		PN_Search.add(TB_SearchPTMSCD);
		
		PN_Search.add(LB2_SearchWHCD);
		PN_Search.add(LB2_SearchWHName);
		PN_Search.add(LB2_SearchPost);
		PN_Search.add(LB2_SearchAdd);
		PN_Search.add(LB2_SearchCom);
		
		PN_Search.add(LB2_SearchTel);
		PN_Search.add(LB2_SearchFax);
		PN_Search.add(LB2_SearchMail);
		PN_Search.add(LB2_SearchPTMSCD);
		
		main_fm.setVisible(true);
		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(450,125,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		Object[][] RtSettingWhMstRt = M100_WhMstRt.RtWhMstRt();
		
		String[] columnNames01 = new String[RtSettingWhMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingWhMstRt.length;i++) {
			columnNames01[1+(int)RtSettingWhMstRt[i][1]] = ""+RtSettingWhMstRt[i][3];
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
		
		for(int i=0;i<RtSettingWhMstRt.length;i++) {
			if("int".equals((String)RtSettingWhMstRt[i][2])||"float".equals((String)RtSettingWhMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtSettingWhMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtSettingWhMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,200,740,420,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(			10,660,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		JLabel LB_RenewBtn  = B100_FrameParts.JLabelSet( 130,640,100,20,"チェック行を" ,11,2);
		main_fm.add(LB_RenewBtn);
		
		//修正ボタン
		JButton RenewBtn = B100_FrameParts.BtnSet(		130,660,100,20,"修正",11);
		main_fm.add(RenewBtn);
		
		//新規登録ボタン
		JButton CreateBtn = B100_FrameParts.BtnSet(		250,660,100,20,"新規登録",11);
		main_fm.add(CreateBtn);
		
		//Excelボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(		370,660,100,20,"Excel出力",11);
		main_fm.add(ExcelBtn);
		
		RenewFg = true;
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					int RowCount = MainFmTableModel.getRowCount();
					for(int i=0;i<RowCount;i++) {
						MainFmTableModel.removeRow(0);
					}

					String GetSearchWHCD   = TB_SearchWHCD.getText();	if(null==GetSearchWHCD  ){GetSearchWHCD   = "";}
					String GetSearchWHName = TB_SearchWHName.getText();	if(null==GetSearchWHName){GetSearchWHName = "";}
					String GetSearchPost   = TB_SearchPost.getText();	if(null==GetSearchPost  ){GetSearchPost   = "";}
					String GetSearchAdd    = TB_SearchAdd.getText();	if(null==GetSearchAdd   ){GetSearchAdd    = "";}
					String GetSearchCom    = TB_SearchCom.getText();	if(null==GetSearchCom   ){GetSearchCom    = "";}
					String GetSearchTel    = TB_SearchTel.getText();	if(null==GetSearchTel   ){GetSearchTel    = "";}
					String GetSearchFax    = TB_SearchFax.getText();	if(null==GetSearchFax   ){GetSearchFax    = "";}
					String GetSearchMail   = TB_SearchMail.getText();	if(null==GetSearchMail  ){GetSearchMail   = "";}		
					String GetSearchPTMSCD = TB_SearchPTMSCD.getText();	if(null==GetSearchPTMSCD){GetSearchPTMSCD = "";}
					
					GetSearchPost = B100_TextControl.num_only_String(GetSearchPost);
					GetSearchTel  = B100_TextControl.num_only_String(GetSearchTel);
					GetSearchFax  = B100_TextControl.num_only_String(GetSearchFax);
					
					ArrayList<String> SearchWHCD = new ArrayList<String>();
					ArrayList<String> SearchWHName = new ArrayList<String>();
					ArrayList<String> SearchPost = new ArrayList<String>();
					ArrayList<String> SearchAdd = new ArrayList<String>();
					ArrayList<String> SearchTel = new ArrayList<String>();
					ArrayList<String> SearchFax = new ArrayList<String>();
					ArrayList<String> SearchMail = new ArrayList<String>();
					ArrayList<String> SearchCom = new ArrayList<String>();
					ArrayList<String> SearchPTMSCD = new ArrayList<String>();
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchWHCD  )){SearchWHCD.add(  GetSearchWHCD);}
					if(!"".equals(GetSearchWHName)){SearchWHName.add(GetSearchWHName);}
					if(!"".equals(GetSearchPost  )){SearchPost.add(  GetSearchPost);}
					if(!"".equals(GetSearchAdd   )){SearchAdd.add(   GetSearchAdd);}
					if(!"".equals(GetSearchCom   )){SearchCom.add(   GetSearchCom);}
					if(!"".equals(GetSearchTel   )){SearchTel.add(   GetSearchTel);}
					if(!"".equals(GetSearchFax   )){SearchFax.add(   GetSearchFax);}
					if(!"".equals(GetSearchMail  )){SearchMail.add(  GetSearchMail);}		
					if(!"".equals(GetSearchPTMSCD)){SearchPTMSCD.add(GetSearchPTMSCD);}
					
					TB_SearchWHCD.setText(GetSearchWHCD);
					TB_SearchWHName.setText(GetSearchWHName);
					TB_SearchPost.setText(GetSearchPost);
					TB_SearchAdd.setText(GetSearchAdd);
					TB_SearchCom.setText(GetSearchCom);
					TB_SearchTel.setText(GetSearchTel);
					TB_SearchFax.setText(GetSearchFax);
					TB_SearchMail.setText(GetSearchMail);
					TB_SearchPTMSCD.setText(GetSearchPTMSCD);

					Object[][] WhMstRt = M100_WhMstRt.WhMstRt(
								SearchWHCD,SearchWHName,SearchPost,
								SearchAdd,SearchTel,SearchFax,SearchMail,
								SearchCom,SearchPTMSCD,
								AllSearch);
					
					for(int i=0;i<WhMstRt.length;i++) {
						Object[] SetOb = new Object[WhMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<WhMstRt[i].length;i01++) {
							SetOb[i01+1] = WhMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<WhMstRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					RenewFg = true;
				}
			}
		});
		//修正ボタン
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				RenewFg = false;
				String TgtWhCd = "";
				int RowCount = MainFmTableModel.getRowCount();
				for(int i=0;i<RowCount;i++) {
					if((boolean)MainFmTableModel.getValueAt(i, 0)) {
						TgtWhCd = ""+MainFmTableModel.getValueAt(i, M100_WhMstRt.ColNoWHCD+1);
					}
				}
				if(null!=TgtWhCd&&!"".equals(TgtWhCd)) {
					SetX=main_fm.getX();
					SetY=main_fm.getY();
	
					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_WhMst_01_RenewAndCreate.WhMstRenewAndCreate(0,0,TgtWhCd);
				}
				RenewFg = true;
			}
		});
				
		//新規登録ボタン
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				RenewFg = false;
				String TgtWhCd = "";
				
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_WhMst_01_RenewAndCreate.WhMstRenewAndCreate(0,0,TgtWhCd);
				RenewFg = true;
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
					B100_TableControl.TableOutPutCsv("出力先選択","倉庫マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","倉庫マスタ検索結果",tb01);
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
				A00001_MstMain.MstMain(0, 0);
			}
		});
	}
}