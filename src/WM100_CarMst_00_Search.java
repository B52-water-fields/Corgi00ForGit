import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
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

public class WM100_CarMst_00_Search{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CarMstSearch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,860,750,"Corgi00車輛検索　WM100_CarMst_00_Search","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00車輛検索.png");
			}
		});
		
		Object[][] DefinitionRt	= M100_CarMstRt.DefinitionRt();
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,820,160,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		JLabel LB_SearchWHCD				= B100_FrameParts.JLabelSet(  0, 25,100,20,(String)DefinitionRt[M100_CarMstRt.ColSearchWHCD][5]					+":",	11,1);
		JLabel LB_SearchShippingCompanyCd	= B100_FrameParts.JLabelSet(  0, 50,100,20,(String)DefinitionRt[M100_CarMstRt.ColSearchShippingCompanyCd][5]	+":",	11,1);
		JLabel LB_SearchCarCd				= B100_FrameParts.JLabelSet(  0, 75,100,20,(String)DefinitionRt[M100_CarMstRt.ColSearchCarCd][5]					+":",	11,1);
		JLabel LB_SearchCarName				= B100_FrameParts.JLabelSet(  0,100,100,20,(String)DefinitionRt[M100_CarMstRt.ColSearchCarName][5]				+":",	11,1);
		JLabel LB_SearchDelFg				= B100_FrameParts.JLabelSet(  0,125,100,20,(String)DefinitionRt[M100_CarMstRt.ColSearchDelFg][5]					+":",	11,1);
		
		final JComboBox  TB_SearchWHCD				= B100_FrameParts.JComboBoxSet( 100, 25,200,20,B100_DefaultVariable.SearchWhList[0],11);					//所属倉庫
		final JComboBox  TB_SearchShippingCompanyCd	= B100_FrameParts.JComboBoxSet( 100, 50,200,20,B100_DefaultVariable.SearchShippingCompanyList[0],11);	//所属会社
		final JTextField TB_SearchCarCd				= B100_FrameParts.JTextFieldSet(100, 75,100,20,"",11,0);	//車輛CD
		final JTextField TB_SearchCarName			= B100_FrameParts.JTextFieldSet(100,100,200,20,"",11,0);	//車輛名
		final JComboBox  TB_SearchDelFg				= B100_FrameParts.JComboBoxSet( 100,125,100,20,B100_DefaultVariable.SearchDelList[0],11);	//削除区分
		
		JLabel LB2_SearchWHCD				= B100_FrameParts.JLabelSet(  0, 25, 50,20,"",		11,0);
		JLabel LB2_SearchShippingCompanyCd	= B100_FrameParts.JLabelSet(  0, 50, 50,20,"",		11,0);
		JLabel LB2_SearchCarCd				= B100_FrameParts.JLabelSet(200, 75, 50,20,B100_DefaultVariable.SearchExact		,	11,0);
		JLabel LB2_SearchCarName			= B100_FrameParts.JLabelSet(300,100, 50,20,B100_DefaultVariable.SearchPartial	,	11,0);
		JLabel LB2_SearchDelFg				= B100_FrameParts.JLabelSet(200,125, 50,20,"",		11,0);
		
		PN_Search.add(LB_SearchWHCD);
		PN_Search.add(LB_SearchShippingCompanyCd);
		PN_Search.add(LB_SearchCarCd);
		PN_Search.add(LB_SearchCarName);
		PN_Search.add(LB_SearchDelFg);
		
		PN_Search.add(TB_SearchWHCD);
		PN_Search.add(TB_SearchShippingCompanyCd);
		PN_Search.add(TB_SearchCarCd);
		PN_Search.add(TB_SearchCarName);
		PN_Search.add(TB_SearchDelFg);
		
		PN_Search.add(LB2_SearchWHCD);
		PN_Search.add(LB2_SearchShippingCompanyCd);
		PN_Search.add(LB2_SearchCarCd);
		PN_Search.add(LB2_SearchCarName);
		PN_Search.add(LB2_SearchDelFg);
		
		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(350,125,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		
		
		Object[][] RtSettingCarMstRt = M100_CarMstRt.RtCarMstRt();
		
		String[] columnNames01 = new String[RtSettingCarMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingCarMstRt.length;i++) {
			columnNames01[1+(int)RtSettingCarMstRt[i][1]] = ""+RtSettingCarMstRt[i][3];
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
		
		for(int i=0;i<RtSettingCarMstRt.length;i++) {
			if("int".equals((String)RtSettingCarMstRt[i][2])||"float".equals((String)RtSettingCarMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtSettingCarMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtSettingCarMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,210,820,395,tb01);
		main_fm.add(scpn01);
		
		//CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(			 10,660,100,20,"csv出力",11);
		main_fm.add(CsvBtn);
		
		JLabel LB_RenewBtn  = B100_FrameParts.JLabelSet(	130,640,100,20,"チェック行を" ,11,2);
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
		
		//Excel取込ボタン
		JButton ExcelEntryBtn = B100_FrameParts.BtnSet(	490,660,100,20,"Excel取込",11);
		main_fm.add(ExcelEntryBtn);
		
		main_fm.setVisible(true);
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
					
					String GetSearchWHCD				= ""+B100_DefaultVariable.SearchWhList[1][TB_SearchWHCD.getSelectedIndex()];								//所属倉庫
					String GetSearchShippingCompanyCd	= ""+B100_DefaultVariable.SearchShippingCompanyList[1][TB_SearchShippingCompanyCd.getSelectedIndex()];	//所属会社
					String GetSearchCarCd= TB_SearchCarCd.getText();
					String GetSearchCarName= TB_SearchCarName.getText();
					String GetSearchDelFg				= ""+B100_DefaultVariable.SearchDelList[1][TB_SearchDelFg.getSelectedIndex()];			//削除区分
					
					if(null==GetSearchWHCD				){GetSearchWHCD = "";}
					if(null==GetSearchShippingCompanyCd	){GetSearchShippingCompanyCd = "";}
					if(null==GetSearchCarCd				){GetSearchCarCd = "";}
					if(null==GetSearchCarName			){GetSearchCarName = "";}
					if(null==GetSearchDelFg				){GetSearchDelFg = "";}
					
					GetSearchWHCD	 			= B100_TextControl.Trim(GetSearchWHCD);
					GetSearchShippingCompanyCd	= B100_TextControl.Trim(GetSearchShippingCompanyCd);
					GetSearchCarCd	 			= B100_TextControl.Trim(GetSearchCarCd);
					GetSearchCarName	 		= B100_TextControl.Trim(GetSearchCarName);
					GetSearchDelFg	 			= B100_TextControl.Trim(GetSearchDelFg);
					
					TB_SearchCarCd.setText(GetSearchCarCd);
					TB_SearchCarName.setText(GetSearchCarName);
					
					ArrayList<String> SearchWHCD = new ArrayList<String>();
					ArrayList<String> SearchShippingCompanyCd = new ArrayList<String>();
					ArrayList<String> SearchCarCd = new ArrayList<String>();
					ArrayList<String> SearchCarName = new ArrayList<String>();
					ArrayList<String> SearchDelFg = new ArrayList<String>();
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchWHCD)){SearchWHCD.add(GetSearchWHCD);}
					if(!"".equals(GetSearchShippingCompanyCd)){SearchShippingCompanyCd.add(GetSearchShippingCompanyCd);}
					if(!"".equals(GetSearchCarCd)){SearchCarCd.add(GetSearchCarCd);}
					if(!"".equals(GetSearchCarName)){SearchCarName.add(GetSearchCarName);}
					if(!"".equals(GetSearchDelFg)){SearchDelFg.add(GetSearchDelFg);}
					
					Object[][] CarMstRt = M100_CarMstRt.CarMstRt(
									SearchWHCD,
									SearchShippingCompanyCd,
									SearchCarCd,
									SearchCarName,
									SearchDelFg,
									AllSearch);
					
					for(int i=0;i<CarMstRt.length;i++) {
						Object[] SetOb= new Object[CarMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<CarMstRt[i].length;i01++) {
							SetOb[i01+1] = CarMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);;
					}
					if(0<CarMstRt.length) {
						B100_TableControl.AddSortON(tb01,MainFmTableModel);
					}else {
						B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
					}
					RenewFg = true;
				}
			}
		});
		
		//修正ボタン押下時の挙動
		RenewBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					String TgtWhCd = "";
					String TgtShippingCompanyCd = "";
					String TgtCar = "";
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtWhCd 				= ""+MainFmTableModel.getValueAt(i, M100_CarMstRt.ColWHCD+1);					if(null==TgtWhCd				) {TgtWhCd="";}
							TgtShippingCompanyCd 	= ""+MainFmTableModel.getValueAt(i, M100_CarMstRt.ColShippingCompanyCd+1);	if(null==TgtShippingCompanyCd	) {TgtShippingCompanyCd="";}
							TgtCar 					= ""+MainFmTableModel.getValueAt(i, M100_CarMstRt.ColCarCd+1);					if(null==TgtCar					) {TgtCar="";}
						}
					}
					if(!"".equals(TgtCar)) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CarMst_01_RenewAndCreate.CarMstRenewAndCreate(0,0,TgtWhCd,TgtShippingCompanyCd,TgtCar);
					}
					RenewFg = true;
				}
			}
		});
		
		//新規登録ボタン押下時の挙動
		CreateBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();

					main_fm.setVisible(false);
					main_fm.dispose();
					WM100_CarMst_01_RenewAndCreate.CarMstRenewAndCreate(0,0,"","","");
					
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
					B100_TableControl.TableOutPutCsv("出力先選択","車輛マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","車輛マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//Excel取込ボタン
		ExcelEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String MSG = "エクセルファイル選択";
					String[] file_type = {".xlsx"};
					String file_type_name = "エクセルファイル";
					String Selected = B100_FileSelect.FileSelect(MSG,file_type,file_type_name);
					
					if(null!=Selected && !Selected.equals(Selected.replace(".xlsx", ""))) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_CarMst_02_ExcelEntry.CarMstExcelEntry(0,0,Selected);
					}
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