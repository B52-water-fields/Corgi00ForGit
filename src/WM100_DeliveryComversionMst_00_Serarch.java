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

public class WM100_DeliveryComversionMst_00_Serarch{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	
	static String[][] PrefecturesCdList;
	static String[][] MunicipalityCd;
	public static void DeliveryComversionMstSerarch(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,900,750,"Corgi00届先変換マスタ検索　WM100_DeliveryComversionMst_00_Serarch","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00届先変換マスタ検索.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,870,180,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(10,0,150,20,"検索条件",11,0);
		PN_Search.add(PN_SearchLabel);
		main_fm.add(PN_Search);
		
		Object[][] DefinitionRt				= M100_DeliveryComversionMstRt.DefinitionRt();
		
		JLabel LB_SearchClGpCD				= B100_FrameParts.JLabelSet(  0, 25,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchClGpCD][5]				+":"	,11,1);
		JLabel LB_SearchCLGpName			= B100_FrameParts.JLabelSet(  0, 50,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchCLGpName][5]				+":"	,11,1);
		JLabel LB_SearchCL_DECD				= B100_FrameParts.JLabelSet(  0, 75,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchCL_DECD][5]				+":"	,11,1);
		JLabel LB_SearchDECD				= B100_FrameParts.JLabelSet(  0,100,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchDECD][5]					+":"	,11,1);
		JLabel LB_SearchDepartmentCd		= B100_FrameParts.JLabelSet(  0,125,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchDepartmentCd][5]			+":"	,11,1);
		
		JLabel LB_SearchDEName				= B100_FrameParts.JLabelSet(300, 25, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchDEName][5]				+":"	,11,1);
		JLabel LB_SearchPost				= B100_FrameParts.JLabelSet(300, 50, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchPost][5]					+":"	,11,1);
		JLabel LB_SearchAdd					= B100_FrameParts.JLabelSet(300, 75, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchAdd][5]					+":"	,11,1);
		JLabel LB_SearchTel					= B100_FrameParts.JLabelSet(300,100, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchTel][5]					+":"	,11,1);
		JLabel LB_SearchFax					= B100_FrameParts.JLabelSet(300,125, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchFax][5]					+":"	,11,1);
		JLabel LB_SearchMail				= B100_FrameParts.JLabelSet(300,150, 50,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchMail][5]					+":"	,11,1);
		
		JLabel LB_SearchSetName				= B100_FrameParts.JLabelSet(500, 25,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchSetName][5]				+":"	,11,1);
		JLabel LB_SearchCom					= B100_FrameParts.JLabelSet(500, 50,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchCom][5]					+":"	,11,1);
		JLabel LB_SearchDelFg				= B100_FrameParts.JLabelSet(500, 75,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchDelFg][5]					+":"	,11,1);
		JLabel LB_SearchMstPriorityFirstFg	= B100_FrameParts.JLabelSet(500,100,100,20,(String)DefinitionRt[M100_DeliveryComversionMstRt.ColSearchMstPriorityFirstFg][5]	+":"	,11,1);
		
		String[] PriorityFirstFg = B100_DefaultVariable.SearchPriorityFirstFg;
		
		final JTextField  TB_SearchClGpCD			= B100_FrameParts.JTextFieldSet(	100, 25,100,20,"",11,0);			//荷主グループCD
		final JTextField  TB_SearchCLGpName			= B100_FrameParts.JTextFieldSet(	100, 50,150,20,"",10,0);			//荷主グループ名
		final JTextField  TB_SearchCL_DECD			= B100_FrameParts.JTextFieldSet(	100, 75,100,20,"",11,0);			//荷主届先CD
		final JTextField  TB_SearchDECD				= B100_FrameParts.JTextFieldSet(	100,100,100,20,"",11,0);			//届先CD
		final JTextField  TB_SearchDepartmentCd		= B100_FrameParts.JTextFieldSet(	100,125,100,20,"",11,0);			//届先部署CD
		
		final JTextField  TB_SearchDEName			= B100_FrameParts.JTextFieldSet(	350, 25,100,20,"",11,0);			//届先名
		final JTextField  TB_SearchPost				= B100_FrameParts.JTextFieldSet(	350, 50,100,20,"",11,0);			//郵便
		final JTextField  TB_SearchAdd				= B100_FrameParts.JTextFieldSet(	350, 75,100,20,"",11,0);			//住所
		final JTextField  TB_SearchTel				= B100_FrameParts.JTextFieldSet(	350,100,100,20,"",11,0);			//電話
		final JTextField  TB_SearchFax				= B100_FrameParts.JTextFieldSet(	350,125,100,20,"",11,0);			//FAX
		final JTextField  TB_SearchMail				= B100_FrameParts.JTextFieldSet(	350,150,100,20,"",11,0);			//MAIL
		
		final JTextField  TB_SearchSetName			= B100_FrameParts.JTextFieldSet(	600, 25,100,20,"",11,0);			//送り状登録名
		final JTextField  TB_SearchCom				= B100_FrameParts.JTextFieldSet(	600, 50,100,20,"",11,0);			//コメント
		final JComboBox   TB_SearchDelFg= B100_FrameParts.JComboBoxSet( 				600, 75,100,20,B100_DefaultVariable.SearchDelList[0],11);	//削除区分
		final JComboBox   TB_SearchMstPriorityFirstFg= B100_FrameParts.JComboBoxSet( 600,100,100,20,PriorityFirstFg,11);			//届先マスタ優先
		
		JLabel LB2_SearchClGpCD				= B100_FrameParts.JLabelSet(200, 25, 50,20,B100_DefaultVariable.SearchExact		,11,0);
		//JLabel LB2_SearchCLGpName			= B100_FrameParts.JLabelSet(200, 50, 50,20,""			,11,0);
		JLabel LB2_SearchCL_DECD			= B100_FrameParts.JLabelSet(200, 75, 50,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchDECD				= B100_FrameParts.JLabelSet(200,100, 50,20,B100_DefaultVariable.SearchExact		,11,0);
		JLabel LB2_SearchDepartmentCd		= B100_FrameParts.JLabelSet(200,125, 50,20,B100_DefaultVariable.SearchExact		,11,0);
		
		JLabel LB2_SearchDEName				= B100_FrameParts.JLabelSet(450, 25, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchPost				= B100_FrameParts.JLabelSet(450, 50, 50,20,B100_DefaultVariable.SearchPrefix		,11,0);
		JLabel LB2_SearchAdd				= B100_FrameParts.JLabelSet(450, 75, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchTel				= B100_FrameParts.JLabelSet(450,100, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchFax				= B100_FrameParts.JLabelSet(450,125, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchMail				= B100_FrameParts.JLabelSet(450,150, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		
		JLabel LB2_SearchSetName			= B100_FrameParts.JLabelSet(700, 25, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchCom				= B100_FrameParts.JLabelSet(700, 50, 50,20,B100_DefaultVariable.SearchPartial	,11,0);
		JLabel LB2_SearchDelFg				= B100_FrameParts.JLabelSet(700, 75, 50,20,""			,11,0);
		JLabel LB2_SearchMstPriorityFirstFg	= B100_FrameParts.JLabelSet(700,100, 50,20,""			,11,0);
		
		TB_SearchClGpCD.setText(A00000_Main.ClGp);
		if(!"".equals(A00000_Main.ClGp)) {
			ArrayList<String> SearchClGpCD 		= new ArrayList<String>();
			ArrayList<String> SearchCLGpName 	= new ArrayList<String>();
			ArrayList<String> SearchPost 		= new ArrayList<String>();
			ArrayList<String> SearchAdd 		= new ArrayList<String>();
			ArrayList<String> SearchTel 		= new ArrayList<String>();
			ArrayList<String> SearchFax 		= new ArrayList<String>();
			ArrayList<String> SearchMail 		= new ArrayList<String>();
			ArrayList<String> SearchCom 		= new ArrayList<String>();
			boolean AllSearch = false;
			
			SearchClGpCD.add(A00000_Main.ClGp);
			
			Object[][] ClGpMstRt = M100_ClGpMstRt.ClGpMstRt(
					SearchClGpCD,
					SearchCLGpName,
					SearchPost,
					SearchAdd,
					SearchTel,
					SearchFax,
					SearchMail,
					SearchCom,
					AllSearch);
			if(0<ClGpMstRt.length) {
				TB_SearchCLGpName.setText(""+ClGpMstRt[0][M100_ClGpMstRt.ColCLGpName01]);
			}
		}
		TB_SearchClGpCD.setEnabled(false);
		TB_SearchCLGpName.setEnabled(false);
		
		PN_Search.add(LB_SearchClGpCD);
		PN_Search.add(LB_SearchCLGpName);
		PN_Search.add(LB_SearchCL_DECD);
		PN_Search.add(LB_SearchDECD);
		PN_Search.add(LB_SearchDepartmentCd);
		PN_Search.add(LB_SearchDEName);
		PN_Search.add(LB_SearchPost);
		PN_Search.add(LB_SearchAdd);
		PN_Search.add(LB_SearchTel);
		PN_Search.add(LB_SearchFax);
		PN_Search.add(LB_SearchMail);
		PN_Search.add(LB_SearchSetName);
		PN_Search.add(LB_SearchCom);
		PN_Search.add(LB_SearchDelFg);
		PN_Search.add(LB_SearchMstPriorityFirstFg);
		
		PN_Search.add(TB_SearchClGpCD);
		PN_Search.add(TB_SearchCLGpName);
		PN_Search.add(TB_SearchCL_DECD);
		PN_Search.add(TB_SearchDECD);
		PN_Search.add(TB_SearchDepartmentCd);
		PN_Search.add(TB_SearchDEName);
		PN_Search.add(TB_SearchPost);
		PN_Search.add(TB_SearchAdd);
		PN_Search.add(TB_SearchTel);
		PN_Search.add(TB_SearchFax);
		PN_Search.add(TB_SearchMail);
		PN_Search.add(TB_SearchSetName);
		PN_Search.add(TB_SearchCom);
		PN_Search.add(TB_SearchDelFg);
		PN_Search.add(TB_SearchMstPriorityFirstFg);
		
		PN_Search.add(LB2_SearchClGpCD);
		//PN_Search.add(LB2_SearchCLGpName);
		PN_Search.add(LB2_SearchCL_DECD);
		PN_Search.add(LB2_SearchDECD);
		PN_Search.add(LB2_SearchDepartmentCd);
		PN_Search.add(LB2_SearchDEName);
		PN_Search.add(LB2_SearchPost);
		PN_Search.add(LB2_SearchAdd);
		PN_Search.add(LB2_SearchTel);
		PN_Search.add(LB2_SearchFax);
		PN_Search.add(LB2_SearchMail);
		PN_Search.add(LB2_SearchSetName);
		PN_Search.add(LB2_SearchCom);
		PN_Search.add(LB2_SearchDelFg);
		PN_Search.add(LB2_SearchMstPriorityFirstFg);

		//検索ボタン
		JButton SearchBtn = B100_FrameParts.BtnSet(600,150,100,20,"検索",11);
		PN_Search.add(SearchBtn);
		
		Object[][] RtDeliveryComversionMstRt = M100_DeliveryComversionMstRt.RtDeliveryComversionMstRt();
		
		String[] columnNames01 = new String[RtDeliveryComversionMstRt.length+1];
		
		columnNames01[0] = "Fg";
		for(int i=0;i<RtDeliveryComversionMstRt.length;i++) {
			columnNames01[1+(int)RtDeliveryComversionMstRt[i][1]] = ""+RtDeliveryComversionMstRt[i][3];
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
		
		for(int i=0;i<RtDeliveryComversionMstRt.length;i++) {
			if("int".equals((String)RtDeliveryComversionMstRt[i][2])||"float".equals((String)RtDeliveryComversionMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtDeliveryComversionMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtDeliveryComversionMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,230,870,375,tb01);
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
		
		//Excel出力ボタン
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
					
					String GetSearchClGpCD 				= TB_SearchClGpCD.getText();
					String GetSearchCL_DECD 			= TB_SearchCL_DECD.getText();
					String GetSearchDECD 				= TB_SearchDECD.getText();
					String GetSearchDepartmentCd 		= TB_SearchDepartmentCd.getText();
					String GetSearchDEName 				= TB_SearchDEName.getText();
					String GetSearchPost 				= TB_SearchPost.getText();
					String GetSearchAdd 				= TB_SearchAdd.getText();
					String GetSearchTel 				= TB_SearchTel.getText();
					String GetSearchFax 				= TB_SearchFax.getText();
					String GetSearchMail 				= TB_SearchMail.getText();
					String GetSearchSetName 			= TB_SearchSetName.getText();
					String GetSearchCom 				= TB_SearchCom.getText();
					String GetSearchDelFg 				= B100_DefaultVariable.SearchDelList[1][TB_SearchDelFg.getSelectedIndex()];
					String GetSearchMstPriorityFirstFg	= "";
					
					switch(TB_SearchMstPriorityFirstFg.getSelectedIndex()) {
						case 0:
							GetSearchMstPriorityFirstFg	= "";
							break;
						case 1:
							GetSearchMstPriorityFirstFg	= "0";
							break;
						case 2:
							GetSearchMstPriorityFirstFg	= "1";
							break;
						default:
							GetSearchMstPriorityFirstFg	= "";
							break;
					}
					
					if(null==GetSearchClGpCD				){GetSearchClGpCD				= "";}
					if(null==GetSearchCL_DECD				){GetSearchCL_DECD				= "";}
					if(null==GetSearchDECD					){GetSearchDECD					= "";}
					if(null==GetSearchDepartmentCd			){GetSearchDepartmentCd			= "";}
					if(null==GetSearchDEName				){GetSearchDEName				= "";}
					if(null==GetSearchPost					){GetSearchPost					= "";}
					if(null==GetSearchAdd					){GetSearchAdd					= "";}
					if(null==GetSearchTel					){GetSearchTel					= "";}
					if(null==GetSearchFax					){GetSearchFax					= "";}
					if(null==GetSearchMail					){GetSearchMail					= "";}
					if(null==GetSearchSetName				){GetSearchSetName				= "";}
					if(null==GetSearchCom					){GetSearchCom					= "";}
					if(null==GetSearchDelFg					){GetSearchDelFg				= "";}
					if(null==GetSearchMstPriorityFirstFg	){GetSearchMstPriorityFirstFg	= "";}
					
					GetSearchClGpCD				= B100_TextControl.Trim(GetSearchClGpCD);
					GetSearchCL_DECD			= B100_TextControl.Trim(GetSearchCL_DECD);
					GetSearchDECD				= B100_TextControl.Trim(GetSearchDECD);
					GetSearchDepartmentCd		= B100_TextControl.Trim(GetSearchDepartmentCd);
					GetSearchDEName				= B100_TextControl.Trim(GetSearchDEName);
					GetSearchPost				= B100_TextControl.Trim(GetSearchPost);
					GetSearchAdd				= B100_TextControl.Trim(GetSearchAdd);
					GetSearchTel				= B100_TextControl.Trim(GetSearchTel);
					GetSearchFax				= B100_TextControl.Trim(GetSearchFax);
					GetSearchMail				= B100_TextControl.Trim(GetSearchMail);
					GetSearchSetName			= B100_TextControl.Trim(GetSearchSetName);
					GetSearchCom				= B100_TextControl.Trim(GetSearchCom);
					GetSearchDelFg				= B100_TextControl.Trim(GetSearchDelFg);
					GetSearchMstPriorityFirstFg	= B100_TextControl.Trim(GetSearchMstPriorityFirstFg);
					
					GetSearchPost				= B100_TextControl.num_only_String(GetSearchPost);
					GetSearchTel				= B100_TextControl.num_only_String(GetSearchTel);
					GetSearchFax				= B100_TextControl.num_only_String(GetSearchFax);
					GetSearchDelFg				= B100_TextControl.num_only_String(GetSearchDelFg);
					GetSearchMstPriorityFirstFg	= B100_TextControl.num_only_String(GetSearchMstPriorityFirstFg);
					
					ArrayList<String> SearchClGpCD 				= new ArrayList<String>();
					ArrayList<String> SearchCLGpName 			= new ArrayList<String>();
					ArrayList<String> SearchCL_DECD 			= new ArrayList<String>();
					ArrayList<String> SearchDECD 				= new ArrayList<String>();
					ArrayList<String> SearchDepartmentCd 		= new ArrayList<String>();
					ArrayList<String> SearchDEName 				= new ArrayList<String>();
					ArrayList<String> SearchPost 				= new ArrayList<String>();
					ArrayList<String> SearchAdd 				= new ArrayList<String>();
					ArrayList<String> SearchTel 				= new ArrayList<String>();
					ArrayList<String> SearchFax 				= new ArrayList<String>();
					ArrayList<String> SearchMail 				= new ArrayList<String>();
					ArrayList<String> SearchSetName 			= new ArrayList<String>();
					ArrayList<String> SearchCom 				= new ArrayList<String>();
					ArrayList<String> SearchDelFg 				= new ArrayList<String>();
					ArrayList<String> SearchMstPriorityFirstFg	= new ArrayList<String>();
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchClGpCD				)){SearchClGpCD.add(				GetSearchClGpCD);}
					if(!"".equals(GetSearchCL_DECD				)){SearchCL_DECD.add(				GetSearchCL_DECD);}
					if(!"".equals(GetSearchDECD					)){SearchDECD.add(					GetSearchDECD);}
					if(!"".equals(GetSearchDepartmentCd			)){SearchDepartmentCd.add(			GetSearchDepartmentCd);}
					if(!"".equals(GetSearchDEName				)){SearchDEName.add(				GetSearchDEName);}
					if(!"".equals(GetSearchPost					)){SearchPost.add(					GetSearchPost);}
					if(!"".equals(GetSearchAdd					)){SearchAdd.add(					GetSearchAdd);}
					if(!"".equals(GetSearchTel					)){SearchTel.add(					GetSearchTel);}
					if(!"".equals(GetSearchFax					)){SearchFax.add(					GetSearchFax);}
					if(!"".equals(GetSearchMail					)){SearchMail.add(					GetSearchMail);}
					if(!"".equals(GetSearchSetName				)){SearchSetName.add(				GetSearchSetName);}
					if(!"".equals(GetSearchCom					)){SearchCom.add(					GetSearchCom);}
					if(!"".equals(GetSearchDelFg				)){SearchDelFg.add(					GetSearchDelFg);}
					if(!"".equals(GetSearchMstPriorityFirstFg	)){SearchMstPriorityFirstFg.add(	GetSearchMstPriorityFirstFg);}
					
					Object[][] DeliveryComversionMstRt = M100_DeliveryComversionMstRt.DeliveryComversionMstRt(
										SearchClGpCD,
										SearchCLGpName,
										SearchCL_DECD,
										SearchDECD,
										SearchDepartmentCd,
										SearchDEName,
										SearchPost,
										SearchAdd,
										SearchTel,
										SearchFax,
										SearchMail,
										SearchSetName,
										SearchCom,
										SearchDelFg,
										SearchMstPriorityFirstFg,
										AllSearch);
					
					for(int i=0;i<DeliveryComversionMstRt.length;i++) {
						Object[] SetOb= new Object[DeliveryComversionMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<DeliveryComversionMstRt[i].length;i01++) {
							SetOb[i01+1] = DeliveryComversionMstRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					if(0<DeliveryComversionMstRt.length) {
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
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							SetX=main_fm.getX();
							SetY=main_fm.getY();

							main_fm.setVisible(false);
							main_fm.dispose();
							
							WM100_DeliveryComversionMst_01_RenewAndCreate.DeliveryComversionMstRenewAndCreate(0,0,""+MainFmTableModel.getValueAt(i,M100_DeliveryComversionMstRt.ColClGpCD+1),""+MainFmTableModel.getValueAt(i,M100_DeliveryComversionMstRt.ColCL_DECD+1));
						}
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
					
					WM100_DeliveryComversionMst_01_RenewAndCreate.DeliveryComversionMstRenewAndCreate(0,0,"","");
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
					B100_TableControl.TableOutPutCsv("出力先選択","届先変換マスタ検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","届先変換マスタ検索結果",tb01);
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
						WM100_DeliveryComversionMst_02_ExcelEntry.DeliveryComversionMstExcelEntry(0,0,Selected);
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