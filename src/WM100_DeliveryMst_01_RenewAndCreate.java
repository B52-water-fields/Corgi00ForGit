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

public class WM100_DeliveryMst_01_RenewAndCreate{
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	public static void DeliveryMstRenewAndCreate(int x,int y,String DECD,String DepartmentCd) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		if(null==DECD) {DECD = "";}
		if(null==DepartmentCd) {DepartmentCd = "";}
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,500,750,"Corgi00届先マスタ登録・更新　WM100_DeliveryMst_01_RenewAndCreate","");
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
				B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00届先マスタ登録・更新.png");
			}
		});
		if(!"JIS".equals(DepartmentCd)) {
			main_fm.add(entry_btn);
		}
		Object[][] RtDeliveryMstRt			= M100_DeliveryMstRt.RtDeliveryMstRt();
		
		JLabel LB_DECD				= B100_FrameParts.JLabelSet(  0, 40,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDECD][3]				+":",	11,1);
		JLabel LB_DepartmentCd		= B100_FrameParts.JLabelSet(  0, 65,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDepartmentCd][3]	+":",	11,1);
		JLabel LB_DEName01			= B100_FrameParts.JLabelSet(  0, 90,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDEName01][3]		+":",	11,1);
		JLabel LB_DEName02			= B100_FrameParts.JLabelSet(  0,115,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDEName02][3]		+":",	11,1);
		JLabel LB_DEName03			= B100_FrameParts.JLabelSet(  0,140,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDEName03][3]		+":",	11,1);
		JLabel LB_Post				= B100_FrameParts.JLabelSet(  0,165,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColPost][3]				+":",	11,1);
		JLabel LB_Add01				= B100_FrameParts.JLabelSet(  0,190,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColAdd01][3]			+":",	11,1);
		JLabel LB_Add02				= B100_FrameParts.JLabelSet(  0,215,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColAdd02][3]			+":",	11,1);
		JLabel LB_Add03				= B100_FrameParts.JLabelSet(  0,240,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColAdd03][3]			+":",	11,1);
		JLabel LB_Tel				= B100_FrameParts.JLabelSet(  0,265,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColTel][3]				+":",	11,1);
		JLabel LB_Fax				= B100_FrameParts.JLabelSet(  0,290,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColFax][3]				+":",	11,1);
		JLabel LB_Mail				= B100_FrameParts.JLabelSet(  0,315,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColMail][3]				+":",	11,1);
		JLabel LB_Com01				= B100_FrameParts.JLabelSet(  0,340,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColCom01][3]			+":",	11,1);
		JLabel LB_Com02				= B100_FrameParts.JLabelSet(  0,365,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColCom02][3]			+":",	11,1);
		JLabel LB_Com03				= B100_FrameParts.JLabelSet(  0,390,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColCom03][3]			+":",	11,1);
		JLabel LB_PrefecturesCd		= B100_FrameParts.JLabelSet(  0,415,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColPrefecturesCd][3]	+":",	11,1);
		JLabel LB_MunicipalityCd	= B100_FrameParts.JLabelSet(  0,440,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColMunicipalityCd][3]	+":",	11,1);
		JLabel LB_PTMSCD			= B100_FrameParts.JLabelSet(  0,465,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColPTMSCD][3]			+":",	11,1);
		JLabel LB_EntryDate			= B100_FrameParts.JLabelSet(  0,490,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColEntryDate][3]		+":",	11,1);
		JLabel LB_UpdateDate		= B100_FrameParts.JLabelSet(  0,515,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColUpdateDate][3]		+":",	11,1);
		JLabel LB_EntryUser			= B100_FrameParts.JLabelSet(  0,540,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColEntryUser][3]		+":",	11,1);
		JLabel LB_UpdateUser		= B100_FrameParts.JLabelSet(  0,565,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColUpdateUser][3]		+":",	11,1);
		JLabel LB_FirstClient		= B100_FrameParts.JLabelSet(  0,590,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColFirstClient][3]		+":",	11,1);
		JLabel LB_LastClient		= B100_FrameParts.JLabelSet(  0,615,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColLastClient][3]		+":",	11,1);
		JLabel LB_DelFg				= B100_FrameParts.JLabelSet(  0,640,100,20,(String)RtDeliveryMstRt[M100_DeliveryMstRt.ColDelFg][3]			+":",	11,1);
		JLabel LB_MSG				= B100_FrameParts.JLabelSet(  0,665,300,20,"JIS届先は郵便番号マスタから生成してください",	11,1);

		final JTextField TB_DECD			= B100_FrameParts.JTextFieldSet(100, 40,100,20,"",11,0);			//届先コード
		final JTextField TB_DepartmentCd	= B100_FrameParts.JTextFieldSet(100, 65,100,20,"",11,0);			//部署CD
		final JTextField TB_DEName01		= B100_FrameParts.JTextFieldSet(100, 90,250,20,"",11,0);			//届先表記名
		final JTextField TB_DEName02		= B100_FrameParts.JTextFieldSet(100,115,250,20,"",11,0);			//届先正式名
		final JTextField TB_DEName03		= B100_FrameParts.JTextFieldSet(100,140,250,20,"",11,0);			//届先略名
		final JTextField TB_Post			= B100_FrameParts.JTextFieldSet(100,165,100,20,"",11,0);			//届先郵便
		final JTextField TB_Add01			= B100_FrameParts.JTextFieldSet(100,190,250,20,"",11,0);			//届先住所1
		final JTextField TB_Add02			= B100_FrameParts.JTextFieldSet(100,215,250,20,"",11,0);			//届先住所2
		final JTextField TB_Add03			= B100_FrameParts.JTextFieldSet(100,240,250,20,"",11,0);			//届先住所3
		final JTextField TB_Tel				= B100_FrameParts.JTextFieldSet(100,265,100,20,"",11,0);			//届先電話
		final JTextField TB_Fax				= B100_FrameParts.JTextFieldSet(100,290,100,20,"",11,0);			//届先FAX
		final JTextField TB_Mail			= B100_FrameParts.JTextFieldSet(100,315,100,20,"",11,0);			//届先MAIL
		final JTextField TB_Com01			= B100_FrameParts.JTextFieldSet(100,340,250,20,"",11,0);			//コメント1
		final JTextField TB_Com02			= B100_FrameParts.JTextFieldSet(100,365,250,20,"",11,0);			//コメント2
		final JTextField TB_Com03			= B100_FrameParts.JTextFieldSet(100,390,250,20,"",11,0);			//コメント3
		final JTextField TB_PrefecturesCd	= B100_FrameParts.JTextFieldSet(100,415,100,20,"",11,0);			//JIS県CD2桁
		final JTextField TB_MunicipalityCd	= B100_FrameParts.JTextFieldSet(100,440,100,20,"",11,0);			//JISCD5桁
		final JTextField TB_PTMSCD			= B100_FrameParts.JTextFieldSet(100,465,100,20,"",11,0);			//基幹SYS発着CD
		final JTextField TB_EntryDate		= B100_FrameParts.JTextFieldSet(100,490,250,20,"",11,0);			//データ登録日時
		final JTextField TB_UpdateDate		= B100_FrameParts.JTextFieldSet(100,515,250,20,"",11,0);			//データ更新日時
		final JTextField TB_EntryUser		= B100_FrameParts.JTextFieldSet(100,540,250,20,"",11,0);			//登録者コード
		final JTextField TB_UpdateUser		= B100_FrameParts.JTextFieldSet(100,565,250,20,"",11,0);			//更新者コード
		final JTextField TB_FirstClient		= B100_FrameParts.JTextFieldSet(100,590,250,20,"",11,0);			//登録した荷主
		final JTextField TB_LastClient		= B100_FrameParts.JTextFieldSet(100,615,250,20,"",11,0);			//更新した荷主
		final JComboBox  TB_DelFg			= B100_FrameParts.JComboBoxSet( 100,640,100,20,B100_DefaultVariable.DelList[0],11);	//削除区分
		
		//部署追加ボタン
		JButton AddDepartmentCdBtn = B100_FrameParts.BtnSet(210,65,100,20,"部署追加",11);
		
		if(!"".equals(DECD) && !"".equals(DepartmentCd)) {
			
			ArrayList<String> SearchDECD = new ArrayList<String>();
			ArrayList<String> SearchDepartmentCd = new ArrayList<String>();
			ArrayList<String> SearchDEName = new ArrayList<String>();
			ArrayList<String> SearchPost = new ArrayList<String>();
			ArrayList<String> SearchAdd = new ArrayList<String>();
			ArrayList<String> SearchTel = new ArrayList<String>();
			ArrayList<String> SearchFax = new ArrayList<String>();
			ArrayList<String> SearchMail = new ArrayList<String>();
			ArrayList<String> SearchCom = new ArrayList<String>();
			ArrayList<String> SearchPrefecturesCd = new ArrayList<String>();
			ArrayList<String> SearchMunicipalityCd = new ArrayList<String>();
			ArrayList<String> SearchDelFg = new ArrayList<String>();
			boolean SearcNotJis = false;
			boolean SearchTelExactMatch = false;
			boolean AllSearch = false;
			
			SearchDECD.add(DECD);
			SearchDepartmentCd.add(DepartmentCd);
			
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
				TB_DECD.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDECD]);
				TB_DepartmentCd.setText(	""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDepartmentCd]);
				TB_DEName01.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName01]);
				TB_DEName02.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName02]);
				TB_DEName03.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDEName03]);
				TB_Post.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColPost]);
				TB_Add01.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd01]);
				TB_Add02.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd02]);
				TB_Add03.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColAdd03]);
				TB_Tel.setText(				""+DeliveryMstRt[0][M100_DeliveryMstRt.ColTel]);
				TB_Fax.setText(				""+DeliveryMstRt[0][M100_DeliveryMstRt.ColFax]);
				TB_Mail.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColMail]);
				TB_Com01.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColCom01]);
				TB_Com02.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColCom02]);
				TB_Com03.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColCom03]);
				TB_PrefecturesCd.setText(	""+DeliveryMstRt[0][M100_DeliveryMstRt.ColPrefecturesCd]);
				TB_MunicipalityCd.setText(	""+DeliveryMstRt[0][M100_DeliveryMstRt.ColMunicipalityCd]);
				TB_PTMSCD.setText(			""+DeliveryMstRt[0][M100_DeliveryMstRt.ColPTMSCD]);
				TB_EntryDate.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColEntryDate]);
				TB_UpdateDate.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColUpdateDate]);
				TB_EntryUser.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColEntryUser]);
				TB_UpdateUser.setText(		""+DeliveryMstRt[0][M100_DeliveryMstRt.ColUpdateUser]);
				TB_FirstClient.setText(		"("+DeliveryMstRt[0][22]+")"+DeliveryMstRt[0][M100_DeliveryMstRt.ColFirstClientName]);
				TB_LastClient.setText(		"("+DeliveryMstRt[0][23]+")"+DeliveryMstRt[0][M100_DeliveryMstRt.ColLastClientName]);
				for(int i=0;i<B100_DefaultVariable.DelList[1].length;i++) {
					if(B100_DefaultVariable.DelList[1][i].equals(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDelFg])) {
						TB_DelFg.setSelectedIndex(i);
					}
				}
				
				//JISコード届け先はメンテナンス禁止
				if("JIS".equals(""+DeliveryMstRt[0][M100_DeliveryMstRt.ColDepartmentCd])) {
					TB_DECD.setEnabled(false);
					TB_DepartmentCd.setEnabled(false);
					TB_DEName01.setEnabled(false);
					TB_DEName02.setEnabled(false);
					TB_DEName03.setEnabled(false);
					TB_Post.setEnabled(false);
					TB_Add01.setEnabled(false);
					TB_Add02.setEnabled(false);
					TB_Add03.setEnabled(false);
					TB_Tel.setEnabled(false);
					TB_Fax.setEnabled(false);
					TB_Mail.setEnabled(false);
					TB_Com01.setEnabled(false);
					TB_Com02.setEnabled(false);
					TB_Com03.setEnabled(false);
					TB_PrefecturesCd.setEnabled(false);
					TB_MunicipalityCd.setEnabled(false);
					TB_PTMSCD.setEnabled(false);
					TB_EntryDate.setEnabled(false);
					TB_UpdateDate.setEnabled(false);
					TB_EntryUser.setEnabled(false);
					TB_UpdateUser.setEnabled(false);
					TB_FirstClient.setEnabled(false);
					TB_LastClient.setEnabled(false);
					TB_DelFg.setEnabled(false);
					main_fm.add(LB_MSG);
				}else {
					main_fm.add(AddDepartmentCdBtn);
				}
			}
		}
		
		TB_DECD.setEnabled(false);
		TB_DepartmentCd.setEnabled(false);
		
		TB_EntryDate.setEnabled(false);
		TB_UpdateDate.setEnabled(false);
		TB_EntryUser.setEnabled(false);
		TB_UpdateUser.setEnabled(false);
		TB_FirstClient.setEnabled(false);
		TB_LastClient.setEnabled(false);

		main_fm.add(LB_DECD);
		main_fm.add(LB_DepartmentCd);
		main_fm.add(LB_DEName01);
		main_fm.add(LB_DEName02);
		main_fm.add(LB_DEName03);
		main_fm.add(LB_Post);
		main_fm.add(LB_Add01);
		main_fm.add(LB_Add02);
		main_fm.add(LB_Add03);
		main_fm.add(LB_Tel);
		main_fm.add(LB_Fax);
		main_fm.add(LB_Mail);
		main_fm.add(LB_Com01);
		main_fm.add(LB_Com02);
		main_fm.add(LB_Com03);
		main_fm.add(LB_PrefecturesCd);
		main_fm.add(LB_MunicipalityCd);
		main_fm.add(LB_PTMSCD);
		main_fm.add(LB_EntryDate);
		main_fm.add(LB_UpdateDate);
		main_fm.add(LB_EntryUser);
		main_fm.add(LB_UpdateUser);
		main_fm.add(LB_FirstClient);
		main_fm.add(LB_LastClient);
		main_fm.add(LB_DelFg);

		main_fm.add(TB_DECD);
		main_fm.add(TB_DepartmentCd);
		main_fm.add(TB_DEName01);
		main_fm.add(TB_DEName02);
		main_fm.add(TB_DEName03);
		main_fm.add(TB_Post);
		main_fm.add(TB_Add01);
		main_fm.add(TB_Add02);
		main_fm.add(TB_Add03);
		main_fm.add(TB_Tel);
		main_fm.add(TB_Fax);
		main_fm.add(TB_Mail);
		main_fm.add(TB_Com01);
		main_fm.add(TB_Com02);
		main_fm.add(TB_Com03);
		main_fm.add(TB_PrefecturesCd);
		main_fm.add(TB_MunicipalityCd);
		main_fm.add(TB_PTMSCD);
		main_fm.add(TB_EntryDate);
		main_fm.add(TB_UpdateDate);
		main_fm.add(TB_EntryUser);
		main_fm.add(TB_UpdateUser);
		main_fm.add(TB_FirstClient);
		main_fm.add(TB_LastClient);
		main_fm.add(TB_DelFg);
		
		main_fm.setVisible(true);
		RenewFg = true;
		
		/*----------------------------------------------------
		同一届け先候補をリストアップ
		----------------------------------------------------*/
		final JFrame SameDelivery_fm = B100_FrameParts.FrameCreate(x,y,640,500,"Corgi00届先マスタ登録・更新　WM100_DeliveryMst_01_RenewAndCreate","");
		JLabel SameDelivery_userinfo = B100_FrameParts.UserInfo();
		JButton SameDelivery_exit_btn = B100_FrameParts.ExitBtn();
		
		SameDelivery_fm.add(SameDelivery_userinfo);
		SameDelivery_fm.add(SameDelivery_exit_btn);
		
		JButton SameDeliverySnapshotBtn = B100_FrameParts.SnapshotBtn();
		SameDelivery_fm.add(SameDeliverySnapshotBtn);
		//スナップショットボタン押下時の挙動
		SameDeliverySnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SameDeliverySnapshotBtn,"Corgi00届先マスタ登録・更新.png");
			}
		});
		JLabel LB_Msg  = B100_FrameParts.JLabelSet(	10,40,300,20,"以下の届先と重複していませんか？" ,11,0);
		SameDelivery_fm.add(LB_Msg);
		
		String[] columnNames01 = {
								"Fg"
								,"届先CD"
								,"部署CD"
								,"届先表記名"
								,"届先住所"};
		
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
		column = columnModel01.getColumn( 1);	column.setPreferredWidth( 80*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//届先CD
		column = columnModel01.getColumn( 2);	column.setPreferredWidth( 80*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//部署CD
		column = columnModel01.getColumn( 3);	column.setPreferredWidth(250*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//届先表記名
		column = columnModel01.getColumn( 4);	column.setPreferredWidth(250*A00000_Main.Mul/A00000_Main.Div);	column.setCellRenderer(B100_FrameParts.leftCellRenderer());	//届先住所
		
		//スクロール用設定
		JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,60,610,300,tb01);
		SameDelivery_fm.add(scpn01);
		
		//重複無視ボタン
		JLabel LB_Set  = B100_FrameParts.JLabelSet(	10,360,150,20,"重複を無視して" ,11,0);
		SameDelivery_fm.add(LB_Set);
		JButton SetBtn = B100_FrameParts.BtnSet(		10,380,100,20,"新規登録",11);
		SameDelivery_fm.add(SetBtn);
		
		//登録やり直しボタン
		JLabel LB_MstEntry  = B100_FrameParts.JLabelSet(	160,360,150,20,"チェックした届先で" ,11,0);
		SameDelivery_fm.add(LB_MstEntry);
		JButton MstEntryBtn = B100_FrameParts.BtnSet(		160,380,100,20,"登録やり直し",11);
		SameDelivery_fm.add(MstEntryBtn);
		
		//上書きボタン
		JLabel LB_CdEntry  = B100_FrameParts.JLabelSet(	310,360,150,20,"チェックした届先を" ,11,0);
		SameDelivery_fm.add(LB_CdEntry);
		JButton CdEntryBtn = B100_FrameParts.BtnSet(		310,380,100,20,"上書",11);
		SameDelivery_fm.add(CdEntryBtn);
		
		//新規部署扱い
		JLabel LB_NewDept  = B100_FrameParts.JLabelSet(	460,360,150,20,"チェックした届先の" ,11,0);
		SameDelivery_fm.add(LB_NewDept);
		JButton NewDeptBtn = B100_FrameParts.BtnSet(		460,380,100,20,"新規部署扱い",11);
		SameDelivery_fm.add(NewDeptBtn);
		
		
		SameDelivery_exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					
					SameDelivery_fm.setVisible(false);
					SameDelivery_fm.dispose();
					
					RenewFg = true;
				}
			}
		});
		
		//重複無視ボタン押下時の挙動
		SetBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					boolean KickFg = false;
					
					String GetDECD = M100_DeliveryMstRt.DeliveryCdGet(1)[0];
					String GetDepartmentCd = "0000";
					
					KickFg = true;
					
					if(KickFg) {
						String GetDEName01		= TB_DEName01.getText();
						String GetDEName02		= TB_DEName02.getText();
						String GetDEName03		= TB_DEName03.getText();
						String GetPost			= TB_Post.getText();
						String GetAdd01			= TB_Add01.getText();
						String GetAdd02			= TB_Add02.getText();
						String GetAdd03			= TB_Add03.getText();
						String GetTel			= TB_Tel.getText();
						String GetFax			= TB_Fax.getText();
						String GetMail			= TB_Mail.getText();
						String GetCom01			= TB_Com01.getText();
						String GetCom02			= TB_Com02.getText();
						String GetCom03			= TB_Com03.getText();
						String GetPrefecturesCd	= TB_PrefecturesCd.getText();
						String GetMunicipalityCd= TB_MunicipalityCd.getText();
						String GetPTMSCD		= TB_PTMSCD.getText();
						String GetDelFg 		= B100_DefaultVariable.DelList[1][TB_DelFg.getSelectedIndex()];
						
						DeliveryEntry(
								GetDECD,
								GetDepartmentCd,
								GetDEName01,
								GetDEName02,
								GetDEName03,
								GetPost,
								GetAdd01,
								GetAdd02,
								GetAdd03,
								GetTel,
								GetFax,
								GetMail,
								GetCom01,
								GetCom02,
								GetCom03,
								GetPrefecturesCd,
								GetMunicipalityCd,
								GetPTMSCD,
								GetDelFg
								);
						SetX=main_fm.getX();
						SetY=main_fm.getY();
						
						SameDelivery_fm.setVisible(false);
						SameDelivery_fm.dispose();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_DeliveryMst_01_RenewAndCreate.DeliveryMstRenewAndCreate(0, 0,GetDECD,GetDepartmentCd);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//登録やり直しボタン押下時の挙動
		MstEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					boolean KickFg = false;
					
					String GetDECD = "";
					String GetDepartmentCd = "";
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {;
							GetDECD = ""+MainFmTableModel.getValueAt(i, 1);
							GetDepartmentCd = ""+MainFmTableModel.getValueAt(i, 2);
							KickFg = true;
						}
					}
					if(KickFg) {
						SetX=main_fm.getX();
						SetY=main_fm.getY();
						
						SameDelivery_fm.setVisible(false);
						SameDelivery_fm.dispose();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_DeliveryMst_01_RenewAndCreate.DeliveryMstRenewAndCreate(0, 0,GetDECD,GetDepartmentCd);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//上書きボタン押下時の挙動
		CdEntryBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					boolean KickFg = false;
					
					String GetDECD = "";
					String GetDepartmentCd = "";
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							GetDECD = ""+MainFmTableModel.getValueAt(i, 1);
							GetDepartmentCd = ""+MainFmTableModel.getValueAt(i, 2);
							KickFg = true;
						}
					}
					if(KickFg) {
						TB_DECD.setText(GetDECD);
						TB_DepartmentCd.setText(GetDepartmentCd);

						String GetDEName01		= TB_DEName01.getText();
						String GetDEName02		= TB_DEName02.getText();
						String GetDEName03		= TB_DEName03.getText();
						String GetPost			= TB_Post.getText();
						String GetAdd01			= TB_Add01.getText();
						String GetAdd02			= TB_Add02.getText();
						String GetAdd03			= TB_Add03.getText();
						String GetTel			= TB_Tel.getText();
						String GetFax			= TB_Fax.getText();
						String GetMail			= TB_Mail.getText();
						String GetCom01			= TB_Com01.getText();
						String GetCom02			= TB_Com02.getText();
						String GetCom03			= TB_Com03.getText();
						String GetPrefecturesCd	= TB_PrefecturesCd.getText();
						String GetMunicipalityCd= TB_MunicipalityCd.getText();
						String GetPTMSCD		= TB_PTMSCD.getText();
						String GetDelFg 		= B100_DefaultVariable.DelList[1][TB_DelFg.getSelectedIndex()];
						
						DeliveryEntry(
								GetDECD,
								GetDepartmentCd,
								GetDEName01,
								GetDEName02,
								GetDEName03,
								GetPost,
								GetAdd01,
								GetAdd02,
								GetAdd03,
								GetTel,
								GetFax,
								GetMail,
								GetCom01,
								GetCom02,
								GetCom03,
								GetPrefecturesCd,
								GetMunicipalityCd,
								GetPTMSCD,
								GetDelFg
								);
						SetX=main_fm.getX();
						SetY=main_fm.getY();
						
						SameDelivery_fm.setVisible(false);
						SameDelivery_fm.dispose();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_DeliveryMst_01_RenewAndCreate.DeliveryMstRenewAndCreate(0, 0,GetDECD,GetDepartmentCd);
					}
					RenewFg = true;
				}
			}
		});
		
		//新規部署扱い押下時の挙動
		NewDeptBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
					boolean KickFg = false;
					
					String GetDECD = "";
					String GetDepartmentCd = "";
					
					for(int i=0;i<RowCount;i++) {
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							GetDECD = ""+MainFmTableModel.getValueAt(i, 1);
							GetDepartmentCd = M100_DeliveryMstRt.NewDepartmentCd(GetDECD);
							KickFg = true;
						}
					}
					if(KickFg) {
						TB_DECD.setText(GetDECD);
						TB_DepartmentCd.setText(GetDepartmentCd);
						
						String GetDEName01		= TB_DEName01.getText();
						String GetDEName02		= TB_DEName02.getText();
						String GetDEName03		= TB_DEName03.getText();
						String GetPost			= TB_Post.getText();
						String GetAdd01			= TB_Add01.getText();
						String GetAdd02			= TB_Add02.getText();
						String GetAdd03			= TB_Add03.getText();
						String GetTel			= TB_Tel.getText();
						String GetFax			= TB_Fax.getText();
						String GetMail			= TB_Mail.getText();
						String GetCom01			= TB_Com01.getText();
						String GetCom02			= TB_Com02.getText();
						String GetCom03			= TB_Com03.getText();
						String GetPrefecturesCd	= TB_PrefecturesCd.getText();
						String GetMunicipalityCd= TB_MunicipalityCd.getText();
						String GetPTMSCD		= TB_PTMSCD.getText();
						String GetDelFg 		= B100_DefaultVariable.DelList[1][TB_DelFg.getSelectedIndex()];
						
						DeliveryEntry(
								GetDECD,
								GetDepartmentCd,
								GetDEName01,
								GetDEName02,
								GetDEName03,
								GetPost,
								GetAdd01,
								GetAdd02,
								GetAdd03,
								GetTel,
								GetFax,
								GetMail,
								GetCom01,
								GetCom02,
								GetCom03,
								GetPrefecturesCd,
								GetMunicipalityCd,
								GetPTMSCD,
								GetDelFg
								);
						SetX=main_fm.getX();
						SetY=main_fm.getY();
						
						SameDelivery_fm.setVisible(false);
						SameDelivery_fm.dispose();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_DeliveryMst_01_RenewAndCreate.DeliveryMstRenewAndCreate(0, 0,GetDECD,GetDepartmentCd);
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
							if((Boolean)tb01.getValueAt(i,0)){
								MainFmTableModel.setValueAt(setBL, i, 0);
							}
						}else {
	
						}
					}
					RenewFg = true;
				}
			}
		});
		
		//登録ボタン押下時の挙動
		entry_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;

					String GetDECD			= TB_DECD.getText();
					String GetDepartmentCd	= TB_DepartmentCd.getText();
					String GetDEName01		= TB_DEName01.getText();
					String GetDEName02		= TB_DEName02.getText();
					String GetDEName03		= TB_DEName03.getText();
					String GetPost			= TB_Post.getText();
					String GetAdd01			= TB_Add01.getText();
					String GetAdd02			= TB_Add02.getText();
					String GetAdd03			= TB_Add03.getText();
					String GetTel			= TB_Tel.getText();
					String GetFax			= TB_Fax.getText();
					String GetMail			= TB_Mail.getText();
					String GetCom01			= TB_Com01.getText();
					String GetCom02			= TB_Com02.getText();
					String GetCom03			= TB_Com03.getText();
					String GetPrefecturesCd	= TB_PrefecturesCd.getText();
					String GetMunicipalityCd= TB_MunicipalityCd.getText();
					String GetPTMSCD		= TB_PTMSCD.getText();
					String GetDelFg 		= B100_DefaultVariable.DelList[1][TB_DelFg.getSelectedIndex()];
					
					if(null==GetDECD			){GetDECD = "";}
					if(null==GetDepartmentCd	){GetDepartmentCd = "";}
					if(null==GetDEName01		){GetDEName01 = "";}
					if(null==GetDEName02		){GetDEName02 = "";}
					if(null==GetDEName03		){GetDEName03 = "";}
					if(null==GetPost			){GetPost = "";}
					if(null==GetAdd01			){GetAdd01 = "";}
					if(null==GetAdd02			){GetAdd02 = "";}
					if(null==GetAdd03			){GetAdd03 = "";}
					if(null==GetTel				){GetTel = "";}
					if(null==GetFax				){GetFax = "";}
					if(null==GetMail			){GetMail = "";}
					if(null==GetCom01			){GetCom01 = "";}
					if(null==GetCom02			){GetCom02 = "";}
					if(null==GetCom03			){GetCom03 = "";}
					if(null==GetPrefecturesCd	){GetPrefecturesCd = "";}
					if(null==GetMunicipalityCd	){GetMunicipalityCd = "";}
					if(null==GetPTMSCD			){GetPTMSCD = "";}
					if(null==GetDelFg			){GetDelFg = "";}
					
					GetDECD				= B100_TextControl.Trim(GetDECD);
					GetDepartmentCd		= B100_TextControl.Trim(GetDepartmentCd);
					GetDEName01			= B100_TextControl.Trim(GetDEName01);
					GetDEName02			= B100_TextControl.Trim(GetDEName02);
					GetDEName03			= B100_TextControl.Trim(GetDEName03);
					GetPost				= B100_TextControl.Trim(GetPost);
					GetAdd01			= B100_TextControl.Trim(GetAdd01);
					GetAdd02			= B100_TextControl.Trim(GetAdd02);
					GetAdd03			= B100_TextControl.Trim(GetAdd03);
					GetTel				= B100_TextControl.Trim(GetTel);
					GetFax				= B100_TextControl.Trim(GetFax);
					GetMail				= B100_TextControl.Trim(GetMail);
					GetCom01			= B100_TextControl.Trim(GetCom01);
					GetCom02			= B100_TextControl.Trim(GetCom02);
					GetCom03			= B100_TextControl.Trim(GetCom03);
					GetPrefecturesCd	= B100_TextControl.Trim(GetPrefecturesCd);
					GetMunicipalityCd	= B100_TextControl.Trim(GetMunicipalityCd);
					GetPTMSCD			= B100_TextControl.Trim(GetPTMSCD);
					GetDelFg			= B100_TextControl.Trim(GetDelFg);
					
					GetPost				= B100_TextControl.num_only_String(GetPost);
					GetTel				= B100_TextControl.num_only_String(GetTel);
					GetFax				= B100_TextControl.num_only_String(GetFax);
					GetPrefecturesCd	= B100_TextControl.num_only_String(GetPrefecturesCd);
					GetMunicipalityCd	= B100_TextControl.num_only_String(GetMunicipalityCd);
					
					boolean KickFg=false;
					
					if(!"".equals(GetDEName01)) {
						if(!"".equals(GetDECD)) {
							//更新の場合は重複気にしない
							KickFg=true;
							if("".equals(GetDepartmentCd)) {
								GetDepartmentCd = "0000";
							}
						}else {
							//新規の場合　同一郵便番号・同一電話番号の届先があれば候補を出力⇒選択or完全新規
							Object[][] SameDelivery = SameDelivery(GetPost,GetTel);
							
							if(0==SameDelivery.length) {
								String[] DeliveryCdGet = M100_DeliveryMstRt.DeliveryCdGet(1);
								GetDECD = DeliveryCdGet[0];
								GetDepartmentCd = "0000";
								KickFg=true;
							}else {
								int RowCount = MainFmTableModel.getRowCount();
								for(int i=0;i<RowCount;i++) {
									MainFmTableModel.removeRow(0);
								}
								for(int i=0;i<SameDelivery.length;i++) {
									Object[] SetOb = new Object[5];
									
									SetOb[0] = false;
									SetOb[ 1] = ""+SameDelivery[i][M100_DeliveryMstRt.ColDECD];			//届先CD
									SetOb[ 2] = ""+SameDelivery[i][M100_DeliveryMstRt.ColDepartmentCd];	//部署CD
									SetOb[ 3] = ""+SameDelivery[i][M100_DeliveryMstRt.ColDEName01];		//届先名１
									SetOb[ 4] = ""+SameDelivery[i][M100_DeliveryMstRt.ColAdd01]+SameDelivery[i][M100_DeliveryMstRt.ColAdd02]+SameDelivery[i][M100_DeliveryMstRt.ColAdd03];	//届先住所
									
									MainFmTableModel.addRow(SetOb);
								}
								if(0<SameDelivery.length) {
									B100_TableControl.AddSortON(tb01,MainFmTableModel);
								}else {
									B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
								}
								
								SameDelivery_fm.setVisible(true);
							}
							
						}
					}else {
						JOptionPane.showMessageDialog(null, "届先名は必要ですよ");
					}
					
					if(KickFg) {
						DeliveryEntry(
								GetDECD,
								GetDepartmentCd,
								GetDEName01,
								GetDEName02,
								GetDEName03,
								GetPost,
								GetAdd01,
								GetAdd02,
								GetAdd03,
								GetTel,
								GetFax,
								GetMail,
								GetCom01,
								GetCom02,
								GetCom03,
								GetPrefecturesCd,
								GetMunicipalityCd,
								GetPTMSCD,
								GetDelFg
								);
						SetX=main_fm.getX();
						SetY=main_fm.getY();
						
						SameDelivery_fm.setVisible(false);
						SameDelivery_fm.dispose();

						main_fm.setVisible(false);
						main_fm.dispose();
						WM100_DeliveryMst_01_RenewAndCreate.DeliveryMstRenewAndCreate(0, 0,GetDECD,GetDepartmentCd);
					}
					
					RenewFg = true;
				}
			}
		});
		
		//部署追加ボタン押下時の挙動
		AddDepartmentCdBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetDECD = TB_DECD.getText();
					String NewDepartmentCd = M100_DeliveryMstRt.NewDepartmentCd(GetDECD);
					TB_DepartmentCd.setText(NewDepartmentCd);
					RenewFg = true;
				}
			}
		});
		
		//郵便番号フォーカス消失時の挙動
		TB_Post.addFocusListener(new FocusAdapter(){
			@Override
			public void focusLost(FocusEvent e){
				String GetPost = TB_Post.getText();	if(null==GetPost) {GetPost="";}
				GetPost = B100_TextControl.Trim(B100_TextControl.num_only_String(GetPost));
				TB_Post.setText(GetPost);
				TB_PrefecturesCd.setText("");
				TB_MunicipalityCd.setText("");
				
				ArrayList<String> SearchPOST = new ArrayList<String>();
				ArrayList<String> SearchAdd = new ArrayList<String>();
				boolean AllSearch = false;
				boolean PostPerfectMatch = true;
				
				if(!"".equals(GetPost)) {
					SearchPOST.add(GetPost);
				}
				
				Object[][] PostRt = M100_PostMstRt.PostRt(
							SearchPOST,
							SearchAdd,
							AllSearch,
							PostPerfectMatch);
				
				if(0<PostRt.length) {
					boolean KickFg = false;
					String GetAdd01 = TB_Add01.getText();	if(null==GetAdd01) {GetAdd01="";}
					String GetAdd02 = TB_Add02.getText();	if(null==GetAdd02) {GetAdd02="";}
					
					if("".equals(GetAdd01)&&"".equals(GetAdd02)) {
						KickFg = true;
					}
					
					if(!KickFg) {
						int option = JOptionPane.showConfirmDialog(null, "郵便番号を元に住所上書きしますか？","登録確認", JOptionPane.YES_NO_OPTION,
							      JOptionPane.WARNING_MESSAGE);
						if (option == JOptionPane.YES_OPTION){
							KickFg = true;
						}else {
							KickFg = false;
						}
					}
					
					if(KickFg) {
						TB_Add01.setText("");
						TB_Add02.setText("");
						TB_Add03.setText("");
						
						TB_Add01.setText(""+PostRt[0][M100_PostMstRt.ColPREFECTURES]+PostRt[0][M100_PostMstRt.ColMUNICI01]);
						TB_Add02.setText(""+PostRt[0][M100_PostMstRt.ColMUNICI02]);
					}
					if(2<(""+PostRt[0][4]).length()) {
						TB_PrefecturesCd.setText((""+PostRt[0][M100_PostMstRt.ColMUNICIPALITY_CD]).substring(0,2));
					}else {
						TB_PrefecturesCd.setText("");
					}
					TB_MunicipalityCd.setText(""+PostRt[0][M100_PostMstRt.ColMUNICIPALITY_CD]);
				}
			}
		});
		
		//EXITボタン押下時の挙動
		exit_btn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				SetX=main_fm.getX();
				SetY=main_fm.getY();

				SameDelivery_fm.setVisible(false);
				SameDelivery_fm.dispose();
				
				main_fm.setVisible(false);
				main_fm.dispose();
				WM100_DeliveryMst_00_Search.DeliveryMstSearch(0, 0);
			}
		});
	}
	
	private static Object[][] SameDelivery(String GetPost,String GetTel) {
		if(null==GetPost) {GetPost="";}
		if(null==GetTel) {GetTel="";}
		
		ArrayList<String> SearchDECD = new ArrayList<String>();
		ArrayList<String> SearchDepartmentCd = new ArrayList<String>();
		ArrayList<String> SearchDEName = new ArrayList<String>();
		ArrayList<String> SearchPost = new ArrayList<String>();
		ArrayList<String> SearchAdd = new ArrayList<String>();
		ArrayList<String> SearchTel = new ArrayList<String>();
		ArrayList<String> SearchFax = new ArrayList<String>();
		ArrayList<String> SearchMail = new ArrayList<String>();
		ArrayList<String> SearchCom = new ArrayList<String>();
		ArrayList<String> SearchPrefecturesCd = new ArrayList<String>();
		ArrayList<String> SearchMunicipalityCd = new ArrayList<String>();
		ArrayList<String> SearchDelFg = new ArrayList<String>();
		boolean SearcNotJis = false;
		boolean SearchTelExactMatch = true;
		boolean AllSearch = false;
		
		if(null!=GetPost) {
			SearchPost.add(GetPost);
		}
		if(!"".equals(GetTel)) {
			SearchTel.add(GetTel);
		}
		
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
		
		return DeliveryMstRt;
	}
	
	private static void DeliveryEntry(
			String GetDECD,
			String GetDepartmentCd,
			String GetDEName01,
			String GetDEName02,
			String GetDEName03,
			String GetPost,
			String GetAdd01,
			String GetAdd02,
			String GetAdd03,
			String GetTel,
			String GetFax,
			String GetMail,
			String GetCom01,
			String GetCom02,
			String GetCom03,
			String GetPrefecturesCd,
			String GetMunicipalityCd,
			String GetPTMSCD,
			String GetDelFg
			) {
		if(null==GetDECD			){GetDECD 			= "";}
		if(null==GetDepartmentCd	){GetDepartmentCd 	= "";}
		if(null==GetDEName01		){GetDEName01 		= "";}
		if(null==GetDEName02		){GetDEName02 		= "";}
		if(null==GetDEName03		){GetDEName03 		= "";}
		if(null==GetPost			){GetPost 			= "";}
		if(null==GetAdd01			){GetAdd01 			= "";}
		if(null==GetAdd02			){GetAdd02 			= "";}
		if(null==GetAdd03			){GetAdd03 			= "";}
		if(null==GetTel				){GetTel 			= "";}
		if(null==GetFax				){GetFax 			= "";}
		if(null==GetMail			){GetMail 			= "";}
		if(null==GetCom01			){GetCom01 			= "";}
		if(null==GetCom02			){GetCom02 			= "";}
		if(null==GetCom03			){GetCom03 			= "";}
		if(null==GetPrefecturesCd	){GetPrefecturesCd 	= "";}
		if(null==GetMunicipalityCd	){GetMunicipalityCd = "";}
		if(null==GetPTMSCD			){GetPTMSCD 		= "";}
		if(null==GetDelFg			){GetDelFg 			= "";}
		
		GetDECD				= B100_TextControl.Trim(GetDECD);
		GetDepartmentCd		= B100_TextControl.Trim(GetDepartmentCd);
		GetDEName01			= B100_TextControl.Trim(GetDEName01);
		GetDEName02			= B100_TextControl.Trim(GetDEName02);
		GetDEName03			= B100_TextControl.Trim(GetDEName03);
		GetPost				= B100_TextControl.Trim(GetPost);
		GetAdd01			= B100_TextControl.Trim(GetAdd01);
		GetAdd02			= B100_TextControl.Trim(GetAdd02);
		GetAdd03			= B100_TextControl.Trim(GetAdd03);
		GetTel				= B100_TextControl.Trim(GetTel);
		GetFax				= B100_TextControl.Trim(GetFax);
		GetMail				= B100_TextControl.Trim(GetMail);
		GetCom01			= B100_TextControl.Trim(GetCom01);
		GetCom02			= B100_TextControl.Trim(GetCom02);
		GetCom03			= B100_TextControl.Trim(GetCom03);
		GetPrefecturesCd	= B100_TextControl.Trim(GetPrefecturesCd);
		GetMunicipalityCd	= B100_TextControl.Trim(GetMunicipalityCd);
		GetPTMSCD			= B100_TextControl.Trim(GetPTMSCD);
		GetDelFg			= B100_TextControl.Trim(GetDelFg);
		
		GetPost				= B100_TextControl.num_only_String(GetPost);
		GetTel				= B100_TextControl.num_only_String(GetTel);
		GetFax				= B100_TextControl.num_only_String(GetFax);
		GetPrefecturesCd	= B100_TextControl.num_only_String(GetPrefecturesCd);
		GetMunicipalityCd	= B100_TextControl.num_only_String(GetMunicipalityCd);
		
		String now_dtm = B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1];
		
		//現在の市区町村CDを仮格納
		String WorkMunicipalityCd = GetMunicipalityCd;
		
		boolean KickFg = true;
		//郵便番号を元に市区町村CD設定
		if(!"".equals(GetPost)) {
			ArrayList<String> SearchPOST = new ArrayList<String>();
			ArrayList<String> SearchAddT = new ArrayList<String>();
			boolean AllSearch = false;
			boolean PostPerfectMatch = true;
			SearchPOST.add(GetPost);
			
			Object[][] PostRt = M100_PostMstRt.PostRt(SearchPOST, SearchAddT, AllSearch, PostPerfectMatch);
			if(0<PostRt.length) {
				GetMunicipalityCd = ""+PostRt[0][4];
				KickFg = false;
			}
		}
		
		//住所を元に市区町村CD設定それでも無理なら諦めて"00000"設定
		if(KickFg) {
			String[] AddList = {GetAdd01+GetAdd02+GetAdd03};
			
			String[][] AddToMunicipality = M100_PostMstRt.AddToMunicipality(AddList);
			
			GetMunicipalityCd = AddToMunicipality[0][1];
			if("".equals(GetMunicipalityCd)) {GetMunicipalityCd = "00000";}
			
		}
		//設定しようとしている市区町村CDと判定された市区町村Cdが異なる場合確認
		if(GetMunicipalityCd.equals(WorkMunicipalityCd)||"".equals(WorkMunicipalityCd)) {
			
		}else {
			int option = JOptionPane.showConfirmDialog(null, "登録しようとしている市区町村コードが\n正しくない可能性がありますが\n設定値を優先しますか？","登録確認", JOptionPane.YES_NO_OPTION,
				      JOptionPane.WARNING_MESSAGE);
			if (option == JOptionPane.YES_OPTION){
				GetMunicipalityCd = WorkMunicipalityCd;
			}else {
			}
		}
		
		if(2<=GetMunicipalityCd.length()) {
			GetPrefecturesCd = GetMunicipalityCd.substring(0,2);
		}else {
			GetPrefecturesCd = "00";
		}
		
		
		String[][] SetString = {
				{"DECD"				,"1","1",GetDECD}			//届先コード
				,{"DepartmentCd"	,"1","1",GetDepartmentCd}	//部署CD
				,{"DEName01"		,"1","1",GetDEName01}		//届先表記名
				,{"DEName02"		,"1","1",GetDEName02}		//届先正式名
				,{"DEName03"		,"1","1",GetDEName03}		//届先略名
				,{"Post"			,"1","1",GetPost}			//届先郵便
				,{"Add01"			,"1","1",GetAdd01}			//届先住所1
				,{"Add02"			,"1","1",GetAdd02}			//届先住所2
				,{"Add03"			,"1","1",GetAdd03}			//届先住所3
				,{"Tel"				,"1","1",GetTel}			//届先電話
				,{"Fax"				,"1","1",GetFax}			//届先FAX
				,{"Mail"			,"1","1",GetMail}			//届先MAIL
				,{"Com01"			,"1","1",GetCom01}			//コメント1
				,{"Com02"			,"1","1",GetCom02}			//コメント2
				,{"Com03"			,"1","1",GetCom03}			//コメント3
				,{"PrefecturesCd"	,"1","1",GetPrefecturesCd}	//JIS県CD2桁
				,{"MunicipalityCd"	,"1","1",GetMunicipalityCd}	//JIS市区町村CD5桁
				,{"PTMSCD"			,"1","1",GetPTMSCD}			//基幹システム発着地コード
				,{"EntryDate"		,"1","0",now_dtm}			//データ登録日時
				,{"UpdateDate"		,"1","1",now_dtm}			//データ更新日時
				,{"EntryUser"		,"1","0","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//登録者コード
				,{"UpdateUser"		,"1","1","(" + A00000_Main.LoginUserId + ")" + A00000_Main.LoginUserName}	//更新者コード
				,{"FirstClient"		,"1","0","" + A00000_Main.ClCd}	//登録した荷主CD
				,{"LastClient"		,"1","1","" + A00000_Main.ClCd}	//更新した荷主CD
				,{"DelFg"			,"1","1",GetDelFg}	//削除区分

		};
		
		String tgt_table = "KM0040_DELIVERYMST";
		String[][] field_name = new String[SetString.length][3];
		String[][] entry_data = new String[1][SetString.length];
		String[] judg_field = new String[2];
		String[][] judg_data = new String[1][2];
		String TgtDB = "NYANKO";
		int non_msg_fg = 1;

		judg_field[0] = "DECD";				//届先コード
		judg_field[1] = "DepartmentCd";		//部署CD
		judg_data[0][0] = GetDECD;
		judg_data[0][1] = GetDepartmentCd;
		
		for(int i=0;i<SetString.length;i++) {
			field_name[i][0] = SetString[i][0];
			field_name[i][1] = SetString[i][1];
			field_name[i][2] = SetString[i][2];
			entry_data[0][i] = SetString[i][3];
		}
		
		A100_InsertUpdateSQL.RUN_SQLS_EU(tgt_table, field_name, entry_data, judg_field, judg_data, non_msg_fg,TgtDB);
	}
}