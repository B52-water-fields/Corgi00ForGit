import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WM100_CautionMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void CautionMstRenewAndCreate(int x,int y,String CautionCd,String DECD,String DepartmentCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;

		if(null==CautionCd) {CautionCd = "";}
		if(null==DECD) {DECD = "";}
		if(null==DepartmentCd) {DepartmentCd = "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,650,"Corgi00届先注意事項マスタ登録・更新　WM100_CautionMst_01_RenewAndCreate","");
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		JButton entry_btn = B100_FrameParts.EntryBtn();
		
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00届先注意事項マスタ登録・更新.png");
			}
		});
		main_fm.add(entry_btn);
		
		Object[][] RtCautionMstRt = M100_CautionMstRt.RtCautionMstRt();
		
		JLabel LB_CautionCd		= B100_FrameParts.JLabelSet(  0, 40,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColCautionCd][3]			+":"	,11,1);
		JLabel LB_ClGpCD		= B100_FrameParts.JLabelSet(  0, 65,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColClGpCD][3]			+":"	,11,1);
		JLabel LB_CLGpName01	= B100_FrameParts.JLabelSet(  0, 90,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColCLGpName01][3]		+":"	,11,1);
		JLabel LB_DECD			= B100_FrameParts.JLabelSet(  0,115,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColDECD][3]				+":"	,11,1);
		JLabel LB_DepartmentCd	= B100_FrameParts.JLabelSet(  0,140,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColDepartmentCd][3]		+":"	,11,1);
		JLabel LB_DEName01		= B100_FrameParts.JLabelSet(  0,165,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColDEName01][3]			+":"	,11,1);
		JLabel LB_Add01			= B100_FrameParts.JLabelSet(  0,190,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColAdd01][3]				+":"	,11,1);
		JLabel LB_Add02			= B100_FrameParts.JLabelSet(  0,215,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColAdd02][3]				+":"	,11,1);
		JLabel LB_Add03			= B100_FrameParts.JLabelSet(  0,240,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColAdd03][3]				+":"	,11,1);
		JLabel LB_CautionTiming	= B100_FrameParts.JLabelSet(  0,265,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColCautionTiming][3]	+":"	,11,1);
		JLabel LB_CautionName	= B100_FrameParts.JLabelSet(  0,290,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColCautionName][3]		+":"	,11,1);
		JLabel LB_Caution		= B100_FrameParts.JLabelSet(  0,315,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColCaution][3]			+":"	,11,1);
		JLabel LB_EntryDate		= B100_FrameParts.JLabelSet(  0,340,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColEntryDate][3]			+":"	,11,1);
		JLabel LB_UpdateDate	= B100_FrameParts.JLabelSet(  0,365,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColUpdateDate][3]		+":"	,11,1);
		JLabel LB_EntryUser		= B100_FrameParts.JLabelSet(  0,390,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColEntryUser][3]			+":"	,11,1);
		JLabel LB_UpdateUser	= B100_FrameParts.JLabelSet(  0,415,100,20,(String)RtCautionMstRt[M100_CautionMstRt.ColUpdateUser][3]		+":"	,11,1);
		
		final JTextField TB_CautionCd		= B100_FrameParts.JTextFieldSet(100, 40,100,20,"",11,0);			//注意事項コード
		final JTextField TB_ClGpCD			= B100_FrameParts.JTextFieldSet(100, 65,100,20,"",11,0);			//荷主グループコード
		final JTextField TB_CLGpName01		= B100_FrameParts.JTextFieldSet(100, 90,200,20,"",11,0);			//荷主グループ名
		final JTextField TB_DECD			= B100_FrameParts.JTextFieldSet(100,115,100,20,"",11,0);			//届先コード
		final JTextField TB_DepartmentCd	= B100_FrameParts.JTextFieldSet(100,140,100,20,"",11,0);			//部署CD
		final JTextField TB_DEName01		= B100_FrameParts.JTextFieldSet(100,165,200,20,"",11,0);			//届先名
		final JTextField TB_Add01			= B100_FrameParts.JTextFieldSet(100,190,200,20,"",11,0);			//届先住所1
		final JTextField TB_Add02			= B100_FrameParts.JTextFieldSet(100,215,200,20,"",11,0);			//届先住所2
		final JTextField TB_Add03			= B100_FrameParts.JTextFieldSet(100,240,200,20,"",11,0);			//届先住所3
		final JComboBox  TB_CautionTiming	= B100_FrameParts.JComboBoxSet( 100,265,100,20,B100_DefaultVariable.CautionTiming[0],11);	//注意事項タイミング
		final JTextField TB_CautionName		= B100_FrameParts.JTextFieldSet(100,290,150,20,"",11,0);			//注意事項名
		final JTextField TB_Caution			= B100_FrameParts.JTextFieldSet(100,315,300,20,"",11,0);			//注意事項内容
		final JTextField TB_EntryDate		= B100_FrameParts.JTextFieldSet(100,340,200,20,"",11,0);			//データ登録日時
		final JTextField TB_UpdateDate		= B100_FrameParts.JTextFieldSet(100,365,200,20,"",11,0);			//データ更新日時
		final JTextField TB_EntryUser		= B100_FrameParts.JTextFieldSet(100,390,200,20,"",11,0);			//登録者コード
		final JTextField TB_UpdateUser		= B100_FrameParts.JTextFieldSet(100,415,200,20,"",11,0);			//更新者コード
		
		if(!"".equals(CautionCd)&&!"".equals(DECD)) {
			ArrayList<String> SearchCautionCd 		= new ArrayList<String>();
			ArrayList<String> SearchClGpCD 			= new ArrayList<String>();
			ArrayList<String> SearchDECD 			= new ArrayList<String>();
			ArrayList<String> SearchDepartmentCd 	= new ArrayList<String>();
			ArrayList<String> SearchCautionTiming 	= new ArrayList<String>();
			ArrayList<String> SearchCautionName 	= new ArrayList<String>();
			ArrayList<String> SearchCaution 		= new ArrayList<String>();
			ArrayList<String> SearchDeName 			= new ArrayList<String>();
			boolean AllSearch = false;
			
			SearchCautionCd.add(CautionCd);
			SearchDECD.add(DECD);
			SearchDepartmentCd.add(DepartmentCd);
			
			Object[][] CautionMstRt = M100_CautionMstRt.CautionMstRt(
					SearchCautionCd,
					SearchClGpCD,
					SearchDECD,
					SearchDepartmentCd,
					SearchCautionTiming,
					SearchCautionName,
					SearchCaution,
					SearchDeName,
					AllSearch);
			
			for(int i=0;i<CautionMstRt.length;i++) {
				if(CautionCd.equals(""+CautionMstRt[i][M100_CautionMstRt.ColCautionCd]) && DECD.equals(""+CautionMstRt[i][M100_CautionMstRt.ColDECD])) {
					for(int i01=0;i01<B100_DefaultVariable.CautionTiming[1].length;i01++) {
						TB_CautionCd.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColCautionCd]);		//注意事項コード
						TB_ClGpCD.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColClGpCD]);			//荷主グループコード
						TB_CLGpName01.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColCLGpName01]);		//荷主グループ名
						TB_DECD.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColDECD]);			//届先コード
						TB_DepartmentCd.setText(""+CautionMstRt[i][M100_CautionMstRt.ColDepartmentCd]);	//部署CD
						TB_DEName01.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColDEName01]);		//届先名
						TB_Add01.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColAdd01]);			//届先住所1
						TB_Add02.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColAdd02]);			//届先住所2
						TB_Add03.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColAdd03]);			//届先住所3
						TB_CautionName.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColCautionName]);	//注意事項名
						TB_Caution.setText(		""+CautionMstRt[i][M100_CautionMstRt.ColCaution]);			//注意事項内容
						TB_EntryDate.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColEntryDate]);		//データ登録日時
						TB_UpdateDate.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColUpdateDate]);		//データ更新日時
						TB_EntryUser.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColEntryUser]);		//登録者コード
						TB_UpdateUser.setText(	""+CautionMstRt[i][M100_CautionMstRt.ColUpdateUser]);		//更新者コード
						
						if(B100_DefaultVariable.CautionTiming[1][i01].equals(""+CautionMstRt[i][M100_CautionMstRt.ColCautionTiming])) {
							TB_CautionTiming.setSelectedIndex(i01);	//注意事項タイミング
						}
					}
				}
			}
		}
		
		String EntryCom01 = "荷主グループを指定した場合";
		String EntryCom02 = "    対象荷主グループの出荷にのみ注意事項適用されます";
		String EntryCom03 = "部署コードを指定した場合";
		String EntryCom04 = "    特定部署の出荷にのみ注意事項適用されます";
		
		JLabel LB_EntryCom01 = B100_FrameParts.JLabelSet( 10,465,400,20,EntryCom01,11,0);
		JLabel LB_EntryCom02 = B100_FrameParts.JLabelSet( 10,485,400,20,EntryCom02,11,0);
		JLabel LB_EntryCom03 = B100_FrameParts.JLabelSet( 10,510,400,20,EntryCom03,11,0);
		JLabel LB_EntryCom04 = B100_FrameParts.JLabelSet( 10,530,400,20,EntryCom04,11,0);
		
		main_fm.add(LB_EntryCom01);
		main_fm.add(LB_EntryCom02);
		main_fm.add(LB_EntryCom03);
		main_fm.add(LB_EntryCom04);
		
		TB_CautionCd.setEnabled(false);
		TB_CLGpName01.setEnabled(false);
		TB_DEName01.setEnabled(false);
		TB_Add01.setEnabled(false);
		TB_Add02.setEnabled(false);
		TB_Add03.setEnabled(false);
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		
		main_fm.add(LB_CautionCd);
		main_fm.add(LB_ClGpCD);
		main_fm.add(LB_CLGpName01);
		main_fm.add(LB_DECD);
		main_fm.add(LB_DepartmentCd);
		main_fm.add(LB_DEName01);
		main_fm.add(LB_Add01);
		main_fm.add(LB_Add02);
		main_fm.add(LB_Add03);
		main_fm.add(LB_CautionTiming);
		main_fm.add(LB_CautionName);
		main_fm.add(LB_Caution);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		
		main_fm.add(TB_CautionCd);
		main_fm.add(TB_ClGpCD);
		main_fm.add(TB_CLGpName01);
		main_fm.add(TB_DECD);
		main_fm.add(TB_DepartmentCd);
		main_fm.add(TB_DEName01);
		main_fm.add(TB_Add01);
		main_fm.add(TB_Add02);
		main_fm.add(TB_Add03);
		main_fm.add(TB_CautionTiming);
		main_fm.add(TB_CautionName);
		main_fm.add(TB_Caution);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		
		//荷主Grp検索ボタン
		JButton ClGrpSearchBtn = B100_FrameParts.BtnSet(210, 65,100,20,"荷主Grp検索",11);
		main_fm.add(ClGrpSearchBtn);
		
		//届先検索ボタン
		JButton DeliverySearchBtn = B100_FrameParts.BtnSet(210,115,100,20,"届先検索",11);
		main_fm.add(DeliverySearchBtn);
		
		/*----------------------------------------------------------
		荷主Grp検索
		----------------------------------------------------------*/
		final JFrame  ClGrpSearch_fm = B100_FrameParts.FrameCreate(x+20,y+20,600,500,"Corgi00届先注意事項マスタ登録・更新(荷主Grp検索)　WM100_CautionMst_01_RenewAndCreate","");
		JButton  ClGrpSearchexit_btn = B100_FrameParts.ExitBtn();
		
		ClGrpSearch_fm.add(ClGrpSearchexit_btn);
		
		JButton ClGrpSearchSnapshotBtn = B100_FrameParts.SnapshotBtn();
		ClGrpSearch_fm.add(ClGrpSearchSnapshotBtn);
		//スナップショットボタン押下時の挙動
		ClGrpSearchSnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(ClGrpSearchSnapshotBtn,"Corgi00届先注意事項マスタ登録・更新(荷主Grp検索).png");
			}
		});
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;
		
		Object[][] RtSettingClGpMstRt = M100_ClGpMstRt.RtClGpMstRt();
		
		String[] ClGrpSearch_columnNames01 = new String[RtSettingClGpMstRt.length+1];;
		ClGrpSearch_columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingClGpMstRt.length;i++) {
			ClGrpSearch_columnNames01[1+(int)RtSettingClGpMstRt[i][1]] = ""+RtSettingClGpMstRt[i][3];
		}
		
		final DefaultTableModel tableModel_ClGrp = new B100_TableControl.MyTableModel01(ClGrpSearch_columnNames01,0);
		
		final JTable tb_ClGrp = new JTable(tableModel_ClGrp);
		tb_ClGrp.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb_ClGrp.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb_ClGrp.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModel01
		= (DefaultTableColumnModel)tb_ClGrp.getColumnModel();
		
		//列幅初期設定 表示位置設定
		TableColumn column = null;
		
		column = columnModel01.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtSettingClGpMstRt.length;i++) {
			if("int".equals((String)RtSettingClGpMstRt[i][2])||"float".equals((String)RtSettingClGpMstRt[i][2])) {
				column = columnModel01.getColumn(1+(int)RtSettingClGpMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModel01.getColumn(1+(int)RtSettingClGpMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn_ClGrp = B100_FrameParts.JScrollPaneSet(10,125,460,250,tb_ClGrp);
		ClGrpSearch_fm.add(scpn_ClGrp);
		
		Object[][] ClGpMstDefinitionRt	= M100_ClGpMstRt.DefinitionRt();
		
		JLabel LB_SearchGrpName	= B100_FrameParts.JLabelSet(0, 25,100,20,(String)ClGpMstDefinitionRt[M100_ClGpMstRt.ColSearchCLGpName][5]	+":"	,11,1);
		JLabel LB_SearchGrpAdd	= B100_FrameParts.JLabelSet(0, 50,100,20,(String)ClGpMstDefinitionRt[M100_ClGpMstRt.ColSearchAdd][5]			+":"	,11,1);
		JLabel LB_SearchGrpTel	= B100_FrameParts.JLabelSet(0, 75,100,20,(String)ClGpMstDefinitionRt[M100_ClGpMstRt.ColSearchTel][5]			+":"	,11,1);
		
		final JTextField  TB_SearchGrpName	= B100_FrameParts.JTextFieldSet(100, 25,100,20,"",11,0);			//荷主グループ名
		final JTextField  TB_SearchGrpAdd	= B100_FrameParts.JTextFieldSet(100, 50,100,20,"",11,0);			//住所
		final JTextField  TB_SearchGrpTel	= B100_FrameParts.JTextFieldSet(100, 75,100,20,"",11,0);			//TEL
		
		JLabel LB2_SearchGrpName		= B100_FrameParts.JLabelSet(200, 25,100,20,B100_DefaultVariable.SearchPartial,11,0);
		JLabel LB2_SearchGrpAdd			= B100_FrameParts.JLabelSet(200, 50,100,20,B100_DefaultVariable.SearchPartial,11,0);
		JLabel LB2_SearchGrpTel			= B100_FrameParts.JLabelSet(200, 75,100,20,B100_DefaultVariable.SearchPartial,11,0);
		
		ClGrpSearch_fm.add(LB_SearchGrpName);
		ClGrpSearch_fm.add(LB_SearchGrpAdd);
		ClGrpSearch_fm.add(LB_SearchGrpTel);
		
		ClGrpSearch_fm.add(TB_SearchGrpName);
		ClGrpSearch_fm.add(TB_SearchGrpAdd);
		ClGrpSearch_fm.add(TB_SearchGrpTel);
		
		ClGrpSearch_fm.add(LB2_SearchGrpName);
		ClGrpSearch_fm.add(LB2_SearchGrpAdd);
		ClGrpSearch_fm.add(LB2_SearchGrpTel);
		
		JButton ClGrpSearch_Btn = B100_FrameParts.BtnSet(100,100,100,20,"検索",11);
		ClGrpSearch_fm.add(ClGrpSearch_Btn);
		
		JButton ClGrpEntry_Btn = B100_FrameParts.EntryBtn();
		ClGrpSearch_fm.add(ClGrpEntry_Btn);
		
		ClGrpSearchexit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				ClGrpSearch_fm.setVisible(false);
			}
		});
		
		ClGrpEntry_Btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tableModel_ClGrp.getRowCount();
					for(int i=0;i<row_count;i++){
						if((boolean)tableModel_ClGrp.getValueAt(i, 0)) {
							TB_ClGpCD.setText(		""+tableModel_ClGrp.getValueAt(i, 1+M100_ClGpMstRt.ColClGpCD));
							TB_CLGpName01.setText(	""+tableModel_ClGrp.getValueAt(i, 1+M100_ClGpMstRt.ColCLGpName01));
							ClGrpSearch_fm.setVisible(false);
						}
					}
					RenewFg = true;
				}
			}
		});
		
		ClGrpSearch_Btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tableModel_ClGrp.getRowCount();
					for(int i=0;i<row_count;i++){
						tableModel_ClGrp.removeRow(0);
					}

					String GetSearchGrpName	=TB_SearchGrpName.getText();
					String GetSearchGrpAdd	=TB_SearchGrpAdd.getText();
					String GetSearchGrpTel	=TB_SearchGrpTel.getText();
					
					if(null==GetSearchGrpName	){GetSearchGrpName	= "";}
					if(null==GetSearchGrpAdd	){GetSearchGrpAdd	= "";}
					if(null==GetSearchGrpTel	){GetSearchGrpTel	= "";}
					
					GetSearchGrpName	= B100_TextControl.Trim(GetSearchGrpName);
					GetSearchGrpAdd		= B100_TextControl.Trim(GetSearchGrpAdd);
					GetSearchGrpTel		= B100_TextControl.Trim(GetSearchGrpTel);
					
					GetSearchGrpTel		= B100_TextControl.num_only_String(GetSearchGrpTel);
					
					ArrayList<String> SearchClGpCD 		= new ArrayList<String>();
					ArrayList<String> SearchCLGpName 	= new ArrayList<String>();
					ArrayList<String> SearchPost 		= new ArrayList<String>();
					ArrayList<String> SearchAdd 		= new ArrayList<String>();
					ArrayList<String> SearchTel 		= new ArrayList<String>();
					ArrayList<String> SearchFax 		= new ArrayList<String>();
					ArrayList<String> SearchMail 		= new ArrayList<String>();
					ArrayList<String> SearchCom 		= new ArrayList<String>();
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchGrpName	)) {SearchCLGpName.add(GetSearchGrpName);}
					if(!"".equals(GetSearchGrpAdd	)) {SearchAdd.add(GetSearchGrpAdd);}
					if(!"".equals(GetSearchGrpTel	)) {SearchTel.add(GetSearchGrpTel);}
					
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
					
					for(int i=0;i<ClGpMstRt.length;i++) {
						Object[] SetOb = new Object[ClGpMstRt[i].length+1];
						SetOb[0] = false;
						for(int i01=0;i01<ClGpMstRt[i].length;i01++) {
							SetOb[i01+1] = ClGpMstRt[i][i01];
						}
						tableModel_ClGrp.addRow(SetOb);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_ClGrp.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tb_ClGrp.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_ClGrp.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});

		/*----------------------------------------------------------
		届先検索
		----------------------------------------------------------*/
		
		final JFrame DeliverySearch_fm = B100_FrameParts.FrameCreate(x+20,y+20,600,500,"Corgi00届先注意事項マスタ登録・更新(届先検索)　WM100_CautionMst_01_RenewAndCreate","");
		JButton  DeliverySearchexit_btn = B100_FrameParts.ExitBtn();
		
		DeliverySearch_fm.add(DeliverySearchexit_btn);
		
		JButton DeliverySearchSnapshotBtn = B100_FrameParts.SnapshotBtn();
		DeliverySearch_fm.add(DeliverySearchSnapshotBtn);
		//スナップショットボタン押下時の挙動
		DeliverySearchSnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(DeliverySearchSnapshotBtn,"Corgi00届先注意事項マスタ登録・更新(届先検索).png");
			}
		});
		
		DeliverySearchexit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				DeliverySearch_fm.setVisible(false);
			}
		});
		
		//編集可能カラムの指定
		B100_TableControl.RenewTgt = new int[1];
		B100_TableControl.RenewTgt[0] = 0;
		
		Object[][] RtSettingDeliveryMstRt = M100_DeliveryMstRt.RtDeliveryMstRt();
		
		String[] DeliverySearch_columnNames01 = new String[RtSettingDeliveryMstRt.length+1];
		
		DeliverySearch_columnNames01[0] = "Fg";
		for(int i=0;i<RtSettingDeliveryMstRt.length;i++) {
			DeliverySearch_columnNames01[1+(int)RtSettingDeliveryMstRt[i][1]] = ""+RtSettingDeliveryMstRt[i][3];
		}
		
		final DefaultTableModel tableModel_delivery = new B100_TableControl.MyTableModel01(DeliverySearch_columnNames01,0);
		
		final JTable tb_Delivery = new JTable(tableModel_delivery);
		tb_Delivery.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		tb_Delivery.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
		tb_Delivery.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));
		
		DefaultTableColumnModel columnModelDelivery
		= (DefaultTableColumnModel)tb_Delivery.getColumnModel();
		
		//列幅初期設定 表示位置設定
		column = null;
		
		column = columnModelDelivery.getColumn( 0);	column.setPreferredWidth( 30*A00000_Main.Mul/A00000_Main.Div);	//FG
		
		for(int i=0;i<RtSettingDeliveryMstRt.length;i++) {
			if("int".equals((String)RtSettingDeliveryMstRt[i][2])||"float".equals((String)RtSettingDeliveryMstRt[i][2])) {
				column = columnModelDelivery.getColumn(1+(int)RtSettingDeliveryMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.rightCellRenderer());
			}else {
				column = columnModelDelivery.getColumn(1+(int)RtSettingDeliveryMstRt[i][1]);	column.setPreferredWidth( 90*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());
			}
		}
		
		//スクロール用設定
		JScrollPane scpn_Delivery = B100_FrameParts.JScrollPaneSet(10,125,460,250,tb_Delivery);
		DeliverySearch_fm.add(scpn_Delivery);
		
		Object[][] DeliveryMstDefinitionRt	= M100_DeliveryMstRt.DefinitionRt();
		
		JLabel LB_SearchDeliveryName	= B100_FrameParts.JLabelSet(0, 25,100,20,(String)DeliveryMstDefinitionRt[M100_DeliveryMstRt.ColSearchDEName][5]	+":"	,11,1);
		JLabel LB_SearchDeliveryAdd		= B100_FrameParts.JLabelSet(0, 50,100,20,(String)DeliveryMstDefinitionRt[M100_DeliveryMstRt.ColSearchAdd][5]		+":"	,11,1);
		JLabel LB_SearchDeliveryTel		= B100_FrameParts.JLabelSet(0, 75,100,20,(String)DeliveryMstDefinitionRt[M100_DeliveryMstRt.ColSearchTel][5]		+":"	,11,1);
		
		final JTextField  TB_SearchDeliveryName	= B100_FrameParts.JTextFieldSet(100, 25,100,20,"",11,0);			//届先名
		final JTextField  TB_SearchDeliveryAdd	= B100_FrameParts.JTextFieldSet(100, 50,100,20,"",11,0);			//住所
		final JTextField  TB_SearchDeliveryTel	= B100_FrameParts.JTextFieldSet(100, 75,100,20,"",11,0);			//TEL
		
		JLabel LB2_SearchDeliveryName	= B100_FrameParts.JLabelSet(200, 25,100,20,B100_DefaultVariable.SearchPartial,11,0);
		JLabel LB2_SearchDeliveryAdd	= B100_FrameParts.JLabelSet(200, 50,100,20,B100_DefaultVariable.SearchPartial,11,0);
		JLabel LB2_SearchDeliveryTel	= B100_FrameParts.JLabelSet(200, 75,100,20,B100_DefaultVariable.SearchPartial,11,0);
		
		DeliverySearch_fm.add(LB_SearchDeliveryName);
		DeliverySearch_fm.add(LB_SearchDeliveryAdd);
		DeliverySearch_fm.add(LB_SearchDeliveryTel);
		
		DeliverySearch_fm.add(TB_SearchDeliveryName);
		DeliverySearch_fm.add(TB_SearchDeliveryAdd);
		DeliverySearch_fm.add(TB_SearchDeliveryTel);
		
		DeliverySearch_fm.add(LB2_SearchDeliveryName);
		DeliverySearch_fm.add(LB2_SearchDeliveryAdd);
		DeliverySearch_fm.add(LB2_SearchDeliveryTel);
		
		JButton DeliverySearch_Btn = B100_FrameParts.BtnSet(100,100,100,20,"検索",11);
		DeliverySearch_fm.add(DeliverySearch_Btn);
		
		JButton DeliveryEntry_Btn = B100_FrameParts.EntryBtn();
		DeliverySearch_fm.add(DeliveryEntry_Btn);
		
		DeliveryEntry_Btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tableModel_delivery.getRowCount();
					for(int i=0;i<row_count;i++){
						if((boolean)tableModel_delivery.getValueAt(i, 0)) {
							TB_DECD.setText(		""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColDECD));
							TB_DepartmentCd.setText(""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColDepartmentCd));
							TB_DEName01.setText(	""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColDEName01));
							TB_Add01.setText(		""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColAdd01));
							TB_Add02.setText(		""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColAdd02));
							TB_Add03.setText(		""+tableModel_delivery.getValueAt(i, 1+M100_DeliveryMstRt.ColAdd03));
							
							DeliverySearch_fm.setVisible(false);
						}
					}
					RenewFg = true;
				}
			}
		});
		
		DeliverySearch_Btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tableModel_delivery.getRowCount();
					for(int i=0;i<row_count;i++){
						tableModel_delivery.removeRow(0);
					}
					
					String GetSearchDeliveryName	= TB_SearchDeliveryName.getText();
					String GetSearchDeliveryAdd		= TB_SearchDeliveryAdd.getText();
					String GetSearchDeliveryTel		= TB_SearchDeliveryTel.getText();
					
					if(null==GetSearchDeliveryName	){GetSearchDeliveryName	= "";}
					if(null==GetSearchDeliveryAdd	){GetSearchDeliveryAdd	= "";}
					if(null==GetSearchDeliveryTel	){GetSearchDeliveryTel	= "";}
					
					GetSearchDeliveryName	= B100_TextControl.Trim(GetSearchDeliveryName);
					GetSearchDeliveryAdd	= B100_TextControl.Trim(GetSearchDeliveryAdd);
					GetSearchDeliveryTel	= B100_TextControl.Trim(GetSearchDeliveryTel);
					
					GetSearchDeliveryTel	= B100_TextControl.num_only_String(GetSearchDeliveryTel);
					
					ArrayList<String> SearchDECD 			= new ArrayList<String>();
					ArrayList<String> SearchDepartmentCd 	= new ArrayList<String>();
					ArrayList<String> SearchDEName 			= new ArrayList<String>();
					ArrayList<String> SearchPost 			= new ArrayList<String>();
					ArrayList<String> SearchAdd 			= new ArrayList<String>();
					ArrayList<String> SearchTel 			= new ArrayList<String>();
					ArrayList<String> SearchFax 			= new ArrayList<String>();
					ArrayList<String> SearchMail 			= new ArrayList<String>();
					ArrayList<String> SearchCom 			= new ArrayList<String>();
					ArrayList<String> SearchPrefecturesCd 	= new ArrayList<String>();
					ArrayList<String> SearchMunicipalityCd 	= new ArrayList<String>();
					ArrayList<String> SearchDelFg 			= new ArrayList<String>();
					boolean SearcNotJis = true;
					boolean SearchTelExactMatch = false;
					boolean AllSearch = true;
					
					if(!"".equals(GetSearchDeliveryName	)){SearchDEName.add(GetSearchDeliveryName);}
					if(!"".equals(GetSearchDeliveryAdd	)){SearchAdd.add(	GetSearchDeliveryAdd);}
					if(!"".equals(GetSearchDeliveryTel	)){SearchTel.add(	GetSearchDeliveryTel);}
					
					Object[][] DeliveryMstRt = M100_DeliveryMstRt.DeliveryMstRt(
						SearchDECD,
						SearchDepartmentCd,
						SearchDEName,
						SearchPost,
						SearchAdd,
						SearchTel,
						SearchFax,
						SearchMail,
						SearchCom,
						SearchPrefecturesCd,
						SearchMunicipalityCd,
						SearchDelFg,
						SearcNotJis,
						SearchTelExactMatch,
						AllSearch
						);
					
					for(int i=0;i<DeliveryMstRt.length;i++) {
						/*
						部署コードJISは注意事項対象外
						*/
						if(!"JIS".equals(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColDepartmentCd])) {
							Object[] SetOb = new Object[DeliveryMstRt[i].length+1];
							SetOb[0] = false;
							for(int i01=0;i01<DeliveryMstRt[i].length;i01++) {
								SetOb[i01+1] = DeliveryMstRt[i][i01];
							}
							tableModel_delivery.addRow(SetOb);
						}
					}
					
					RenewFg = true;
				}
			}
		});
		
		//チェックボックス操作時の挙動
		tableModel_delivery.addTableModelListener(new TableModelListener(){
			public void tableChanged(TableModelEvent e){
				if(RenewFg) {
					RenewFg = false;
					int row_count = tableModel_delivery.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							tableModel_delivery.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		//届先検索ボタン
		DeliverySearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					DeliverySearch_fm.setVisible(false);
					ClGrpSearch_fm.setVisible(false);
					
					TB_SearchDeliveryName.setText("");
					TB_SearchDeliveryAdd.setText("");
					TB_SearchDeliveryTel.setText("");
					
					int RowCount = tableModel_delivery.getRowCount();
					for(int i=0;i<RowCount;i++) {
						tableModel_delivery.removeRow(0);
					}
					DeliverySearch_fm.setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//荷主Grp検索ボタン押下時の挙動
		ClGrpSearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					DeliverySearch_fm.setVisible(false);
					ClGrpSearch_fm.setVisible(false);
					
					TB_SearchGrpName.setText("");
					TB_SearchGrpAdd.setText("");
					TB_SearchGrpTel.setText("");
					
					int RowCount = tableModel_ClGrp.getRowCount();
					for(int i=0;i<RowCount;i++) {
						tableModel_ClGrp.removeRow(0);
					}
					ClGrpSearch_fm.setVisible(true);
					RenewFg = true;
				}
			}
		});
		
		//荷主グループコードフォーカス消失時の挙動
		TB_ClGpCD.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				if(RenewFg) {
					RenewFg = false;
					TB_CLGpName01.setText("");
					String GetClGpCD = TB_ClGpCD.getText();
					if(null==GetClGpCD) {GetClGpCD="";}
					GetClGpCD = B100_TextControl.Trim(GetClGpCD);
					if(!"".equals(GetClGpCD)) {
						ArrayList<String> SearchClGpCD 		= new ArrayList<String>();
						ArrayList<String> SearchCLGpName 	= new ArrayList<String>();
						ArrayList<String> SearchPost 		= new ArrayList<String>();
						ArrayList<String> SearchAdd 		= new ArrayList<String>();
						ArrayList<String> SearchTel 		= new ArrayList<String>();
						ArrayList<String> SearchFax 		= new ArrayList<String>();
						ArrayList<String> SearchMail 		= new ArrayList<String>();
						ArrayList<String> SearchCom 		= new ArrayList<String>();
						boolean AllSearch = false;
						SearchClGpCD.add(GetClGpCD);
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
							TB_CLGpName01.setText(""+ClGpMstRt[0][M100_ClGpMstRt.ColCLGpName01]);
						}else {
							JOptionPane.showMessageDialog(null, "存在しない荷主グループコードです");
							TB_ClGpCD.setText("");
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//届先コードフォーカス消失時の挙動
		TB_DECD.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				if(RenewFg) {
					RenewFg = false;
					TB_DEName01.setText("");
					TB_Add01.setText("");
					TB_Add02.setText("");
					TB_Add03.setText("");
					
					String GetDECD 			= TB_DECD.getText();
					String GetDepartmentCd 	= TB_DepartmentCd.getText();
					
					if(null==GetDECD		) {GetDECD= "";}
					if(null==GetDepartmentCd) {GetDepartmentCd="";}
					
					GetDECD			= B100_TextControl.Trim(GetDECD);
					GetDepartmentCd	= B100_TextControl.Trim(GetDepartmentCd);
					
					if(!"".equals(GetDECD)) {
						ArrayList<String> SearchDECD 			= new ArrayList<String>();
						ArrayList<String> SearchDepartmentCd 	= new ArrayList<String>();
						ArrayList<String> SearchDEName 			= new ArrayList<String>();
						ArrayList<String> SearchPost 			= new ArrayList<String>();
						ArrayList<String> SearchAdd 			= new ArrayList<String>();
						ArrayList<String> SearchTel 			= new ArrayList<String>();
						ArrayList<String> SearchFax 			= new ArrayList<String>();
						ArrayList<String> SearchMail 			= new ArrayList<String>();
						ArrayList<String> SearchCom 			= new ArrayList<String>();
						ArrayList<String> SearchPrefecturesCd 	= new ArrayList<String>();
						ArrayList<String> SearchMunicipalityCd 	= new ArrayList<String>();
						ArrayList<String> SearchDelFg 			= new ArrayList<String>();
						boolean SearcNotJis = true;
						boolean SearchTelExactMatch = false;
						boolean AllSearch = false;
						
						SearchDECD.add(GetDECD);
						
						Object[][] DeliveryMstRt = M100_DeliveryMstRt.DeliveryMstRt(
							SearchDECD,
							SearchDepartmentCd,
							SearchDEName,
							SearchPost,
							SearchAdd,
							SearchTel,
							SearchFax,
							SearchMail,
							SearchCom,
							SearchPrefecturesCd,
							SearchMunicipalityCd,
							SearchDelFg,
							SearcNotJis,
							SearchTelExactMatch,
							AllSearch
							);
						
						if(0<DeliveryMstRt.length) {
							if("".equals(GetDepartmentCd)) {
								TB_DEName01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName01]);
								TB_Add01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd01]);
								TB_Add02.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd02]);
								TB_Add03.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd03]);
							}else {
								boolean UnHitFg=true;
								for(int i=0;i<DeliveryMstRt.length;i++) {
									if(GetDepartmentCd.equals(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColDepartmentCd])) {
										TB_DEName01.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColDEName01]);
										TB_Add01.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd01]);
										TB_Add02.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd02]);
										TB_Add03.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd03]);
										UnHitFg=false;
									}
								}
								if(UnHitFg) {
									JOptionPane.showMessageDialog(null, "存在しない届先部署です部署設定外します");
									TB_DepartmentCd.setText("");
									TB_DEName01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName01]);
									TB_Add01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd01]);
									TB_Add02.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd02]);
									TB_Add03.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd03]);
								}
							}
						}else {
							JOptionPane.showMessageDialog(null, "存在しない届先です");
							TB_DECD.setText(		"");
							TB_DepartmentCd.setText("");
						}
					}else {
						TB_DECD.setText(		"");
						TB_DepartmentCd.setText("");
					}
					RenewFg = true;
				}
			}
		});
		
		//部署コードフォーカス消失時の挙動
		TB_DepartmentCd.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				if(RenewFg) {
					RenewFg = false;
					TB_DEName01.setText("");
					TB_Add01.setText("");
					TB_Add02.setText("");
					TB_Add03.setText("");
					
					String GetDECD 			= TB_DECD.getText();
					String GetDepartmentCd 	= TB_DepartmentCd.getText();
					
					if(null==GetDECD		) {GetDECD= "";}
					if(null==GetDepartmentCd) {GetDepartmentCd="";}
					
					GetDECD			= B100_TextControl.Trim(GetDECD);
					GetDepartmentCd	= B100_TextControl.Trim(GetDepartmentCd);
					
					if(!"".equals(GetDECD)) {
						ArrayList<String> SearchDECD 			= new ArrayList<String>();
						ArrayList<String> SearchDepartmentCd 	= new ArrayList<String>();
						ArrayList<String> SearchDEName 			= new ArrayList<String>();
						ArrayList<String> SearchPost 			= new ArrayList<String>();
						ArrayList<String> SearchAdd 			= new ArrayList<String>();
						ArrayList<String> SearchTel 			= new ArrayList<String>();
						ArrayList<String> SearchFax 			= new ArrayList<String>();
						ArrayList<String> SearchMail 			= new ArrayList<String>();
						ArrayList<String> SearchCom 			= new ArrayList<String>();
						ArrayList<String> SearchPrefecturesCd 	= new ArrayList<String>();
						ArrayList<String> SearchMunicipalityCd 	= new ArrayList<String>();
						ArrayList<String> SearchDelFg 			= new ArrayList<String>();
						boolean SearcNotJis = true;
						boolean SearchTelExactMatch = false;
						boolean AllSearch = false;
						
						SearchDECD.add(GetDECD);
						
						Object[][] DeliveryMstRt = M100_DeliveryMstRt.DeliveryMstRt(
							SearchDECD,
							SearchDepartmentCd,
							SearchDEName,
							SearchPost,
							SearchAdd,
							SearchTel,
							SearchFax,
							SearchMail,
							SearchCom,
							SearchPrefecturesCd,
							SearchMunicipalityCd,
							SearchDelFg,
							SearcNotJis,
							SearchTelExactMatch,
							AllSearch
							);
						
						if(0<DeliveryMstRt.length) {
							if("".equals(GetDepartmentCd)) {
								TB_DEName01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName01]);
								TB_Add01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd01]);
								TB_Add02.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd02]);
								TB_Add03.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd03]);
							}else {
								boolean UnHitFg=true;
								for(int i=0;i<DeliveryMstRt.length;i++) {
									if(GetDepartmentCd.equals(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColDepartmentCd])) {
										TB_DEName01.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColDEName01]);
										TB_Add01.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd01]);
										TB_Add02.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd02]);
										TB_Add03.setText(""+DeliveryMstRt[i][M100_DeliveryMstRt.ColAdd03]);
										UnHitFg=false;
									}
								}
								if(UnHitFg) {
									JOptionPane.showMessageDialog(null, "存在しない届先部署です部署設定外します");
									TB_DepartmentCd.setText("");
									TB_DEName01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName01]);
									TB_Add01.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd01]);
									TB_Add02.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd02]);
									TB_Add03.setText(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd03]);
								}
							}
						}else {
							JOptionPane.showMessageDialog(null, "存在しない届先です");
							TB_DECD.setText(		"");
							TB_DepartmentCd.setText("");
						}
					}else {
						if(!"".equals(GetDepartmentCd)) {
							JOptionPane.showMessageDialog(null, "存在しない届先部署です部署設定外します");
							TB_DepartmentCd.setText("");
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
				
				String GetCautionCd		= TB_CautionCd.getText();		//注意事項コード
				String GetClGpCD		= TB_ClGpCD.getText();			//荷主グループコード
				String GetDECD			= TB_DECD.getText();			//届先コード
				String GetDepartmentCd	= TB_DepartmentCd.getText();	//部署CD
				String GetCautionTiming	= B100_DefaultVariable.CautionTiming[1][TB_CautionTiming.getSelectedIndex()];	//注意事項タイミング
				String GetCautionName	= TB_CautionName.getText();		//注意事項名
				String GetCaution		= TB_Caution.getText();			//注意事項内容
				
				if(null==GetCautionCd		){GetCautionCd		= "";}
				if(null==GetClGpCD			){GetClGpCD			= "";}
				if(null==GetDECD			){GetDECD			= "";}
				if(null==GetDepartmentCd	){GetDepartmentCd	= "";}
				if(null==GetCautionTiming	){GetCautionTiming	= "";}
				if(null==GetCautionName		){GetCautionName	= "";}
				if(null==GetCaution			){GetCaution		= "";}
				
				GetCautionCd		= B100_TextControl.Trim(GetCautionCd);
				GetClGpCD			= B100_TextControl.Trim(GetClGpCD);
				GetDECD				= B100_TextControl.Trim(GetDECD);
				GetDepartmentCd		= B100_TextControl.Trim(GetDepartmentCd);
				GetCautionTiming	= B100_TextControl.Trim(GetCautionTiming);
				GetCautionName		= B100_TextControl.Trim(GetCautionName);
				GetCaution			= B100_TextControl.Trim(GetCaution);
				
				if(!"".equals(GetDECD)) {
					if("".equals(GetCautionCd)) {GetCautionCd = M100_CautionMstRt.NewCautionCdGet(1)[0];}
					
					String[][] SetString = {
							 {"CautionCd"		,"1","1",GetCautionCd}			//注意事項コード
							,{"ClGpCD"			,"1","1",GetClGpCD}				//荷主グループコード
							,{"DECD"			,"1","1",GetDECD}				//届先コード
							,{"DepartmentCd"	,"1","1",GetDepartmentCd}		//部署CD
							,{"CautionTiming"	,"1","1",GetCautionTiming}		//注意事項タイミング
							,{"CautionName"		,"1","1",GetCautionName}		//注意事項名
							,{"Caution"			,"1","1",GetCaution}			//注意事項内容
							,{"EntryDate"		,"1","0",now_dtm}				//データ登録日時
							,{"UpdateDate"		,"1","1",now_dtm}				//データ更新日時
							,{"EntryUser"		,"1","0","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//登録者コード
							,{"UpdateUser"		,"1","1","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}				//更新者コード
					};
					
					String tgt_table = "KM0090_CAUTION";
					String[][] field_name = new String[SetString.length][3];
					String[][] entry_data = new String[1][SetString.length];
					String[] judg_field = new String[3];
					String[][] judg_data = new String[1][3];
					String TgtDB = "NYANKO";
					int non_msg_fg = 1;
	
					judg_field[0] = "CautionCd";	//注意事項コード
					judg_field[1] = "DECD";			//運送タイプコード
					judg_field[2] = "DepartmentCd";	//部署CD
	
					judg_data[0][0] = GetCautionCd;		//注意事項コード
					judg_data[0][1] = GetDECD;			//届先コード
					judg_data[0][2] = GetDepartmentCd;	//部署CD
					
					for(int i=0;i<SetString.length;i++) {
						field_name[i][0] = SetString[i][0];
						field_name[i][1] = SetString[i][1];
						field_name[i][2] = SetString[i][2];
						entry_data[0][i] = SetString[i][3];
					}
					
					A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
					
					SetX=main_fm.getX();
					SetY=main_fm.getY();
					
					ClGrpSearch_fm.setVisible(false);
					ClGrpSearch_fm.dispose();
					
					DeliverySearch_fm.setVisible(false);
					DeliverySearch_fm.dispose();
					
					main_fm.setVisible(false);
					main_fm.dispose();
					
					CautionMstRenewAndCreate(0,0,GetCautionCd,GetDECD,GetDepartmentCd);
				}else {
					JOptionPane.showMessageDialog(null, "届先の指定は必須です");
				}
			}
		});
		
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();
				
				ClGrpSearch_fm.setVisible(false);
				ClGrpSearch_fm.dispose();
				
				DeliverySearch_fm.setVisible(false);
				DeliverySearch_fm.dispose();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_CautionMst_00_Search.CautionMstSearch(0, 0);
			}
		});
	}
}