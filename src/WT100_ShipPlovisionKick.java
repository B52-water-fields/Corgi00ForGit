import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class WT100_ShipPlovisionKick{
	//出荷予定日の範囲指定で在庫引き当てを行う
	
	static int SetX;
	static int SetY;
	static boolean RenewFg;
	static boolean MsViewMode;
	
	public static void ShipPlovisionKick(int x,int y) {
		A00000_Main.LoginCheck();
		if(0==SetX) {SetX=100;}
		if(0==SetY) {SetY=100;}
		if(x==0) {x=SetX;}
		if(y==0) {y=SetY;}
		RenewFg = false;
		
		final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,770,"在庫引当実施","SP");
		
		JLabel userinfo = B100_FrameParts.UserInfo();
		JButton exit_btn = B100_FrameParts.ExitBtn();
		main_fm.add(userinfo);
		main_fm.add(exit_btn);
		
		JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
		main_fm.add(SnapshotBtn);
		//スナップショットボタン押下時の挙動
		SnapshotBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_Snapshot.Snapshot(SnapshotBtn,"在庫引当実施.png");
			}
		});
		
		//検索条件パネル
		JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,200,"White");
		JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,100,20,"引当対象検索",11,0);
		PN_Search.add(PN_SearchLabel);
		
		//検索条件項目取得
		Object[][] DefinitionRt	= T100_OkuriHdRt.DefinitionRt();
		
		JLabel LB_SearchInvoiceWHCD  = B100_FrameParts.JLabelSet(  0, 25,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchInvoiceWHCD][5]		+":",11,1);
        JLabel LB_SearchClCd         = B100_FrameParts.JLabelSet(  0, 50,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClCd][5]				+":",11,1);
        JLabel LB_SearchClGpCD       = B100_FrameParts.JLabelSet(  0, 75,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClGpCD][5]				+":",10,1);
        JLabel LB_SearchPickupWhCd   = B100_FrameParts.JLabelSet(  0,100,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchPickupWhCd][5]			+":",11,1);
        JLabel LB_SearchWmsStatus    = B100_FrameParts.JLabelSet(  0,125,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchWmsStatus][5]			+":",10,1);
        JLabel LB_SearchPlanDate     = B100_FrameParts.JLabelSet(  0,150,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchPlanDateStr][5]		+":",11,1);
        
        JLabel LB_SearchOkuriNo     = B100_FrameParts.JLabelSet(  375, 25,150,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchOkuriNo][5]		+"複数指定↓",11,2);
		
        final JComboBox TB_SearchInvoiceWHCD = B100_FrameParts.JComboBoxSet(  100, 25,240,20,B100_DefaultVariable.SearchWhList[0],11);
        final JComboBox TB_SearchClCd        = B100_FrameParts.JComboBoxSet(  100, 50,240,20,B100_DefaultVariable.SearchClList[0],11);
        final JComboBox TB_SearchClGpCD      = B100_FrameParts.JComboBoxSet(  100, 75,240,20,B100_DefaultVariable.SearchClGpList[0],11);
        final JComboBox TB_SearchPickupWhCd  = B100_FrameParts.JComboBoxSet(  100,100,240,20,B100_DefaultVariable.SearchWhList[0],11);
        final JComboBox TB_SearchWmsStatus   = B100_FrameParts.JComboBoxSet(	100,125,240,20,B100_DefaultVariable.SearchWmsStatusList[0],11);
        final JFormattedTextField TB_SearchPlanDateStr   = B100_FrameParts.JFormattedTextFieldSet(100,150,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchPlanDateEnd   = B100_FrameParts.JFormattedTextFieldSet(230,150,70,20,"",11,0,"YYYY/MM/DD");
        
        final JTextArea TB_SearchOkuriNo	= B100_FrameParts.JTextAreaSet(11);
		JScrollPane SPSearchOkuriNo 	= B100_FrameParts.JScrollPaneSet(375,50,150,125,TB_SearchOkuriNo);
        
        JLabel LB2_SearchPlanDate   = B100_FrameParts.JLabelSet(210,150,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        
        //予定日進む戻るボタン
        JButton SearchPlanDateStrAfterBtn   	= B100_FrameParts.BtnSet(170,150,40,10,"▲",6);
        JButton SearchPlanDateEndAfterBtn   	= B100_FrameParts.BtnSet(300,150,40,10,"▲",6);
        
        JButton SearchPlanDateStrBeforeBtn   	= B100_FrameParts.BtnSet(170,160,40,10,"▼",6);
        JButton SearchPlanDateEndBeforeBtn   	= B100_FrameParts.BtnSet(300,160,40,10,"▼",6);
        
        PN_Search.add(SearchPlanDateStrAfterBtn);
        PN_Search.add(SearchPlanDateEndAfterBtn);
        
        PN_Search.add(SearchPlanDateStrBeforeBtn);
        PN_Search.add(SearchPlanDateEndBeforeBtn);
        
        SearchPlanDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchPlanDateStr);
			}
		});
        SearchPlanDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchPlanDateEnd);
			}
		});
    	
        SearchPlanDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchPlanDateStr);
			}
		});
        SearchPlanDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchPlanDateEnd);
			}
		});
        
        //検索・条件クリア
        JButton SearchBtn       = B100_FrameParts.BtnSet(240,175,100,20,"検索",11);
        JButton SearchCrearBtn  = B100_FrameParts.BtnSet(100,175,100,20,"条件クリア",10);
        
        PN_Search.add(SearchBtn);
        PN_Search.add(SearchCrearBtn);
		
        //現在ログイン中の倉庫・荷主を初期選択
        TB_SearchInvoiceWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
        TB_SearchClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1],A00000_Main.ClCd,true));
        TB_SearchClGpCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClGpList[1],A00000_Main.ClGp,true));
        TB_SearchPickupWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
        TB_SearchWmsStatus.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWmsStatusList[1],"0",true));
        
        TB_SearchInvoiceWHCD.setEnabled(false);
        TB_SearchClCd.setEnabled(false);
        TB_SearchClGpCD.setEnabled(false);
        TB_SearchPickupWhCd.setEnabled(false);
        TB_SearchWmsStatus.setEnabled(false);
        
        //検索条件出荷予定日終了のデフォルト値を明日に設定する
        TB_SearchPlanDateEnd.setText(B100_DateTimeControl.dtmString2(B100_DateTimeControl.ndate_after(B100_DateTimeControl.dtm()[1],1))[0]);
        
        PN_Search.add(LB_SearchInvoiceWHCD);
        PN_Search.add(LB_SearchClCd);
        PN_Search.add(LB_SearchClGpCD);
        PN_Search.add(LB_SearchPickupWhCd);
        PN_Search.add(LB_SearchWmsStatus);
        PN_Search.add(LB_SearchPlanDate);
        PN_Search.add(LB2_SearchPlanDate);
        PN_Search.add(LB_SearchOkuriNo);
		
        PN_Search.add(TB_SearchInvoiceWHCD);
        PN_Search.add(TB_SearchClCd);
        PN_Search.add(TB_SearchClGpCD);
        PN_Search.add(TB_SearchPickupWhCd);
        PN_Search.add(TB_SearchWmsStatus);
        PN_Search.add(TB_SearchPlanDateStr);
        PN_Search.add(TB_SearchPlanDateEnd);
        PN_Search.add(SPSearchOkuriNo);
        
        main_fm.add(PN_Search);
        
        /**********************************************************************
         * 検索結果テーブル
         **********************************************************************/
        Object[][] RtOkuriHdRt = T100_OkuriHdRt.RtOkuriHdRt();
        String[] columnNames01 = new String[RtOkuriHdRt.length+1];
        columnNames01[0] = "Fg";
        for(int i=0;i<RtOkuriHdRt.length;i++) {
            columnNames01[1+(int)RtOkuriHdRt[i][1]] = ""+RtOkuriHdRt[i][3];
        }

        B100_TableControl.RenewTgt = new int[1];
        B100_TableControl.RenewTgt[0] = 0;
        final DefaultTableModel MainFmTableModel = new B100_TableControl.MyTableModel01(columnNames01,0);
        final JTable tb01 = new JTable(MainFmTableModel);
        tb01.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tb01.setRowHeight(20*A00000_Main.Mul/A00000_Main.Div);
        tb01.setFont(new Font(A00000_Main.DefaultFont, Font.PLAIN, 12*A00000_Main.Mul/A00000_Main.Div));

        DefaultTableColumnModel columnModel01 = (DefaultTableColumnModel)tb01.getColumnModel();
        TableColumn column = columnModel01.getColumn(0);
        column.setPreferredWidth(30*A00000_Main.Mul/A00000_Main.Div);
        for(int i=0;i<RtOkuriHdRt.length;i++) {
            column = columnModel01.getColumn(1+(int)RtOkuriHdRt[i][1]);
            if("int".equals((String)RtOkuriHdRt[i][2]) || "float".equals((String)RtOkuriHdRt[i][2])) {
                column.setPreferredWidth(90*A00000_Main.Mul/A00000_Main.Div);
                column.setCellRenderer(B100_FrameParts.rightCellRenderer());
            }else {
                column.setPreferredWidth(100*A00000_Main.Mul/A00000_Main.Div);
                column.setCellRenderer(B100_FrameParts.leftCellRenderer());
            }
        }
        
        final JCheckBox AllSelect = B100_FrameParts.JCheckBoxSet(10,250,20,20,"全件選択",10);
        AllSelect.setSelected(false);
        main_fm.add(AllSelect);
        
        JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,275,1160,350,tb01);
        main_fm.add(scpn01);
        
        
        //在庫引き当ボタン
        JLabel LB_PlovisionKick 		= B100_FrameParts.JLabelSet(	1070,635,100,20,"チェック行を"	,10,2);
  		JButton PlovisionKickBtn 		= B100_FrameParts.BtnSet(		1070,660,100,20,"在庫引当"		,11);
  		main_fm.add(LB_PlovisionKick);
  		main_fm.add(PlovisionKickBtn);
        
		RenewFg = true;
		main_fm.setVisible(true);
		
		//検索ボタン押下時の挙動
		SearchBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					int RowCount = MainFmTableModel.getRowCount();
			        
			        for(int i=0;i<RowCount;i++) {
			        	MainFmTableModel.removeRow(0);
			        }
					
					String GetSearchInvoiceWHCD		= B100_DefaultVariable.SearchWhList[1][TB_SearchInvoiceWHCD.getSelectedIndex()];
					String GetSearchClCd			= B100_DefaultVariable.SearchClList[1][TB_SearchClCd.getSelectedIndex()];
					String GetSearchClGpCD			= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					String GetSearchPickupWhCd		= B100_DefaultVariable.SearchWhList[1][TB_SearchPickupWhCd.getSelectedIndex()];
					String GetSearchWmsStatus		= B100_DefaultVariable.SearchWmsStatusList[1][TB_SearchWmsStatus.getSelectedIndex()];
			        
					String GetSearchPlanDateStr		= TB_SearchPlanDateStr.getText();
					String GetSearchPlanDateEnd		= TB_SearchPlanDateEnd.getText();
					
					String[] GetSearchOkuriNo		= TB_SearchOkuriNo.getText().split("\n");
					
					
					Object[][] OkuriHdRt	= OkuriHdRt(GetSearchInvoiceWHCD,GetSearchClCd,GetSearchClGpCD,GetSearchPickupWhCd,GetSearchWmsStatus,GetSearchPlanDateStr,GetSearchPlanDateEnd,GetSearchOkuriNo);
					
					AllSelect.setSelected(true);
					
					for(int i=0;i<OkuriHdRt.length;i++) {
						Object[] SetOb = new Object[1+OkuriHdRt[i].length];
						SetOb[0] = true;
						for(int i01=0;i01<OkuriHdRt[i].length;i01++) {
							SetOb[1+i01]	= OkuriHdRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					
					if(0==OkuriHdRt.length) {
			            B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
			        }else {
			            B100_TableControl.AddSortON(tb01,MainFmTableModel);
			        }
					RenewFg = true;
				}
			}
		});
		
		//在庫引き当ボタン押下時の挙動
         PlovisionKickBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String GetSearchInvoiceWHCD		= B100_DefaultVariable.SearchWhList[1][TB_SearchInvoiceWHCD.getSelectedIndex()];
					String GetSearchClCd			= B100_DefaultVariable.SearchClList[1][TB_SearchClCd.getSelectedIndex()];
					String GetSearchClGpCD			= B100_DefaultVariable.SearchClGpList[1][TB_SearchClGpCD.getSelectedIndex()];
					String GetSearchPickupWhCd		= B100_DefaultVariable.SearchWhList[1][TB_SearchPickupWhCd.getSelectedIndex()];
					String GetSearchWmsStatus		= B100_DefaultVariable.SearchWmsStatusList[1][TB_SearchWmsStatus.getSelectedIndex()];
			        
					String GetSearchPlanDateStr		= TB_SearchPlanDateStr.getText();
					String GetSearchPlanDateEnd		= TB_SearchPlanDateEnd.getText();
					
					String[] GetSearchOkuriNo		= TB_SearchOkuriNo.getText().split("\n");
					
					
					int RowCount = MainFmTableModel.getRowCount();
			        ArrayList<String> TgtOkuriNO = new ArrayList<String>();
			        for(int i=0;i<RowCount;i++) {
			        	if((boolean)MainFmTableModel.getValueAt(i,0)) {
			        		TgtOkuriNO.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
			        	}
			        }
			        
			        if(null!=TgtOkuriNO && 0<TgtOkuriNO.size()) {
			        	WT100_ShipPlovision.ShipPlovision(GetSearchInvoiceWHCD,GetSearchClCd,TgtOkuriNO);
			        }
			        
					//再検索
			        for(int i=0;i<RowCount;i++) {
			        	MainFmTableModel.removeRow(0);
			        }
					
					Object[][] OkuriHdRt	= OkuriHdRt(GetSearchInvoiceWHCD,GetSearchClCd,GetSearchClGpCD,GetSearchPickupWhCd,GetSearchWmsStatus,GetSearchPlanDateStr,GetSearchPlanDateEnd,GetSearchOkuriNo);
					
					AllSelect.setSelected(true);
					
					for(int i=0;i<OkuriHdRt.length;i++) {
						Object[] SetOb = new Object[1+OkuriHdRt[i].length];
						SetOb[0] = true;
						for(int i01=0;i01<OkuriHdRt[i].length;i01++) {
							SetOb[1+i01]	= OkuriHdRt[i][i01];
						}
						MainFmTableModel.addRow(SetOb);
					}
					
					if(0==OkuriHdRt.length) {
			            B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
			        }else {
			            B100_TableControl.AddSortON(tb01,MainFmTableModel);
			        }
					
					RenewFg = true;
				}
			}
		});
		
		
		
		//全件選択操作時の挙動
		AllSelect.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					boolean SetBL = true;
					if(AllSelect.isSelected()) {
						SetBL = true;
					}else {
						SetBL = false;
					}
					int RowCount = MainFmTableModel.getRowCount();
			        
			        for(int i=0;i<RowCount;i++) {
			        	MainFmTableModel.setValueAt(SetBL, i, 0);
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
					
					AllSelect.setSelected(false);
					
					TB_SearchInvoiceWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
			        TB_SearchClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1],A00000_Main.ClCd,true));
			        TB_SearchClGpCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClGpList[1],A00000_Main.ClGp,true));
			        TB_SearchPickupWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
			        TB_SearchWmsStatus.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWmsStatusList[1],"0",true));
			        
			        TB_SearchPlanDateStr.setText("");
			        TB_SearchPlanDateEnd.setText("");
			        TB_SearchOkuriNo.setText("");
			        
			        int RowCount = MainFmTableModel.getRowCount();
			        
			        for(int i=0;i<RowCount;i++) {
			        	MainFmTableModel.removeRow(0);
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
				A00001_WorkMain.WorkMain(0,0);
			}
		});
	}
	
	private static Object[][] OkuriHdRt(
			String GetSearchInvoiceWHCD,
			String GetSearchClCd,
			String GetSearchClGpCD,
			String GetSearchPickupWhCd,
			String GetSearchWmsStatus,
	        
			String GetSearchPlanDateStr,
			String GetSearchPlanDateEnd,
			String[] GetSearchOkuriNo
			){
		
		if(null==GetSearchInvoiceWHCD	) {GetSearchInvoiceWHCD = "";}
		if(null==GetSearchClCd 			) {GetSearchClCd 		= "";}
		if(null==GetSearchClGpCD 		) {GetSearchClGpCD 		= "";}
		if(null==GetSearchPickupWhCd 	) {GetSearchPickupWhCd 	= "";}
		if(null==GetSearchWmsStatus 	) {GetSearchWmsStatus 	= "";}
        
		if(null==GetSearchPlanDateStr 	) {GetSearchPlanDateStr = "";}
		if(null==GetSearchPlanDateEnd 	) {GetSearchPlanDateEnd = "";}
		
		if(null==GetSearchOkuriNo		) {GetSearchOkuriNo		= new String[0];}
		
		
		GetSearchInvoiceWHCD 	= B100_TextControl.Trim(GetSearchInvoiceWHCD);
		GetSearchClCd 			= B100_TextControl.Trim(GetSearchClCd);
		GetSearchClGpCD 		= B100_TextControl.Trim(GetSearchClGpCD);
		GetSearchPickupWhCd 	= B100_TextControl.Trim(GetSearchPickupWhCd);
		GetSearchWmsStatus 		= B100_TextControl.Trim(GetSearchWmsStatus);
        
        GetSearchPlanDateStr 	= B100_TextControl.TextToDate(GetSearchPlanDateStr);
        GetSearchPlanDateEnd 	= B100_TextControl.TextToDate(GetSearchPlanDateEnd);
        
        for(int i=0;i<GetSearchOkuriNo.length;i++) {
        	if(null==GetSearchOkuriNo[i]		) {GetSearchOkuriNo[i]		= "";	GetSearchOkuriNo[i]		= B100_TextControl.Trim(GetSearchOkuriNo[i]);}
        }
        
		ArrayList<String> SearchInvoiceWHCD			= new ArrayList<String>();			//倉庫CD
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();			//荷主グループCD
		ArrayList<String> SearchClCd				= new ArrayList<String>();			//荷主CD
		ArrayList<String> SearchOkuriNo				= new ArrayList<String>();			//送り状番号
		ArrayList<String> SearchClDeliNo			= new ArrayList<String>();			//荷主管理番号
		ArrayList<String> SearchPickupWhCd			= new ArrayList<String>();			//集荷倉庫CD
		ArrayList<String> SearchPurposeFG			= new ArrayList<String>();			//目的フラグ
		ArrayList<String> SearchPlanDateStr			= new ArrayList<String>();			//出荷予定日開始
		ArrayList<String> SearchShipDateStr			= new ArrayList<String>();			//出荷実績日開始
		ArrayList<String> SearchSPPlanDateStr		= new ArrayList<String>();			//着日指定開始
		ArrayList<String> SearchSPDateStr			= new ArrayList<String>();			//着日実績開始
		
		ArrayList<String> SearchPlanDateEnd			= new ArrayList<String>();			//出荷予定日終了
		ArrayList<String> SearchShipDateEnd			= new ArrayList<String>();			//出荷実績日終了
		ArrayList<String> SearchSPPlanDateEnd		= new ArrayList<String>();			//着日指定終了
		ArrayList<String> SearchSPDateEnd			= new ArrayList<String>();			//着日実績終了
		
		ArrayList<Float> SearchTotalWeightMin		= new ArrayList<Float>();			//荷物重量(kg)最小
		ArrayList<Float> SearchTotalSizeMin			= new ArrayList<Float>();			//荷物サイズ最小
		ArrayList<Integer> SearchTotalQtyMin		= new ArrayList<Integer>();			//個口数最小
		
		ArrayList<Float> SearchTotalWeightMax		= new ArrayList<Float>();			//荷物重量(kg)最大
		ArrayList<Float> SearchTotalSizeMax			= new ArrayList<Float>();			//荷物サイズ最大
		ArrayList<Integer> SearchTotalQtyMax		= new ArrayList<Integer>();			//個口数最大
		
		ArrayList<String> SearchDeliveryTypeCd01	= new ArrayList<String>();			//運送タイプ01
		ArrayList<String> SearchDeliveryTypeCd02	= new ArrayList<String>();			//運送タイプ02
		ArrayList<String> SearchDeliveryTypeCd03	= new ArrayList<String>();			//運送タイプ03
		ArrayList<String> SearchDeliveryTypeCd04	= new ArrayList<String>();			//運送タイプ04
		ArrayList<String> SearchDeliveryTypeCd05	= new ArrayList<String>();			//運送タイプ05
		
		ArrayList<Integer> SearchCodFG				= new ArrayList<Integer>();			//代引区分
		ArrayList<Integer> SearchCodPayTotalMin		= new ArrayList<Integer>();			//代引収受金額合計最小
		ArrayList<Integer> SearchCodPayTotalMax		= new ArrayList<Integer>();			//代引収受金額合計最大
		
		ArrayList<Integer> SearchChildrenFG			= new ArrayList<Integer>();			//子伝票区分
		ArrayList<String> SearchParentOkuriNo		= new ArrayList<String>();			//親伝票番号
		
		ArrayList<String> SearchNiokuriCd			= new ArrayList<String>();			//荷送人CD
		ArrayList<String> SearchNiokuriDepartmentCd	= new ArrayList<String>();			//荷送人部署CD
		ArrayList<String> SearchNiokuriName			= new ArrayList<String>();			//荷送人名称
		ArrayList<String> SearchNiokuriPost			= new ArrayList<String>();			//荷送人郵便番号
		ArrayList<String> SearchNiokuriAdd			= new ArrayList<String>();			//荷送人住所
		ArrayList<String> SearchNioKuriTel			= new ArrayList<String>();			//荷送人Tel
		ArrayList<String> SearchNioKuriFax			= new ArrayList<String>();			//荷送人Fax
		ArrayList<String> SearchNioKuriMail			= new ArrayList<String>();			//荷送人Mail
		ArrayList<String> SearchNiokuriMunicCd		= new ArrayList<String>();			//荷送人市区町村CD
		
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();			//届先CD
		ArrayList<String> SearchClDeliCd			= new ArrayList<String>();			//荷主届先CD
		ArrayList<String> SearchDeliDepartmentCd	= new ArrayList<String>();			//届先部署CD
		ArrayList<String> SearchDeliName			= new ArrayList<String>();			//届先名称
		ArrayList<String> SearchDeliPost			= new ArrayList<String>();			//届先郵便番号
		ArrayList<String> SearchDeliAdd				= new ArrayList<String>();			//届先住所
		ArrayList<String> SearchDeliTel				= new ArrayList<String>();			//届先Tel
		ArrayList<String> SearchDeliFax				= new ArrayList<String>();			//届先Fax
		ArrayList<String> SearchDeliMail			= new ArrayList<String>();			//届先Mail
		ArrayList<String> SearchDeliMunicCd			= new ArrayList<String>();			//届先市区町村CD
		
		ArrayList<String> SearchCom					= new ArrayList<String>();			//コメント
		ArrayList<Integer> SearchStatus				= new ArrayList<Integer>();			//運送ステータス
		
		ArrayList<Integer> SearchFeeFixFG			= new ArrayList<Integer>();			//運賃確定フラグ
		ArrayList<Integer> SearchReceiptStampFG		= new ArrayList<Integer>();			//受領印フラグ
		ArrayList<Integer> SearchInvoiceStatus		= new ArrayList<Integer>();			//請求ステータス
		
		ArrayList<Integer> SearchWithOutTaxTotalMin	= new ArrayList<Integer>();			//税別運賃合計最小
		ArrayList<Integer> SearchTotalFeeMin		= new ArrayList<Integer>();			//税込運賃合計税込運賃合計
		ArrayList<String> SearchFeeFixDateStr		= new ArrayList<String>();			//運賃確定日時開始
		ArrayList<String> SearchReceiptStampDateStr	= new ArrayList<String>();			//受領印日時開始
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();			//更新日終了
		
		ArrayList<Integer> SearchWithOutTaxTotalMax	= new ArrayList<Integer>();			//税別運賃合計最大
		ArrayList<Integer> SearchTotalFeeMax		= new ArrayList<Integer>();			//税込運賃合計最大
		ArrayList<String> SearchFeeFixDateEnd		= new ArrayList<String>();			//運賃確定日時終了
		ArrayList<String> SearchReceiptStampDateEnd	= new ArrayList<String>();			//受領印日時終了
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();			//登録日終了
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();			//更新日終了
		
		ArrayList<String> SearchEntryUser			= new ArrayList<String>();			//登録者
		ArrayList<String> SearchUpdateUser			= new ArrayList<String>();			//更新者
		ArrayList<String> SearchEntryPG				= new ArrayList<String>();			//登録プログラム
		ArrayList<String> SearchUpdatePG			= new ArrayList<String>();			//更新プログラム
		ArrayList<String> SearchUseFeeBasePtCd		= new ArrayList<String>();			//運転計算タリフ
		ArrayList<Integer> SearchWmsStatus			= new ArrayList<Integer>();			//倉庫出荷ステータス
		ArrayList<String> SearchWmsShipDateStr		= new ArrayList<String>();			//倉庫出荷日時開始
		ArrayList<String> SearchWmsShipDateEnd		= new ArrayList<String>();			//倉庫出荷日時終了
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();			//配車コースグループコード
		ArrayList<String> SearchCourseCD			= new ArrayList<String>();			//配車コースコード
		ArrayList<Integer> SearchCourseCDEda		= new ArrayList<Integer>();			//配車コースコード枝番
		ArrayList<String> SearchPitGrp				= new ArrayList<String>();			//荷物払出ピットグループ
		ArrayList<String> SearchPit					= new ArrayList<String>();			//荷物払出ピット
		
		ArrayList<String> SearchMsItemCd			= new ArrayList<String>();			//商品CD
		ArrayList<String> SearchMsItemName			= new ArrayList<String>();			//商品名
		
		ArrayList<String> SearchClItemCd			= new ArrayList<String>();			//荷主商品CD
		
		ArrayList<String> SearchMsCategoryCd		= new ArrayList<String>();			//カテゴリCD
		ArrayList<String> SearchMsCategoryName		= new ArrayList<String>();			//カテゴリ名
		ArrayList<String> SearchMsTildFG			= new ArrayList<String>();			//温度区分
		ArrayList<String> SearchMsTildName			= new ArrayList<String>();			//温度区分名
		
		ArrayList<String> SearchMsLot				= new ArrayList<String>();			//ロット指定
		ArrayList<String> SearchMsExpDateStr		= new ArrayList<String>();			//賞味期限指定開始
		ArrayList<String> SearchMsExpDateEnd		= new ArrayList<String>();			//賞味期限指定終了
		ArrayList<Integer> SearchMsPackingType		= new ArrayList<Integer>();			//荷姿タイプ
		boolean AllSearch = false;
		
		if(!"".equals(GetSearchInvoiceWHCD	)){SearchInvoiceWHCD.add(GetSearchInvoiceWHCD);}
		if(!"".equals(GetSearchClCd			)){SearchClCd.add(GetSearchClCd);}
		if(!"".equals(GetSearchClGpCD		)){SearchClGpCD.add(GetSearchClGpCD);}
		if(!"".equals(GetSearchPickupWhCd	)){SearchPickupWhCd.add(GetSearchPickupWhCd);}
		if(!"".equals(GetSearchWmsStatus	)){SearchWmsStatus.add(Integer.parseInt(GetSearchWmsStatus));}
        
		if(!"".equals(GetSearchPlanDateStr	)){SearchPlanDateStr.add(GetSearchPlanDateStr);}
		if(!"".equals(GetSearchPlanDateEnd	)){SearchPlanDateEnd.add(GetSearchPlanDateEnd);}
		
		for(int i=0;i<GetSearchOkuriNo.length;i++) {
        	if(!"".equals(GetSearchOkuriNo[i])) {SearchOkuriNo.add(GetSearchOkuriNo[i]);}
        }
		
		Object[][] OkuriHdRt	= T100_OkuriHdRt.OkuriHdRt(
					SearchInvoiceWHCD,			//倉庫CD
					SearchClGpCD,				//荷主グループCD
					SearchClCd,					//荷主CD
					SearchOkuriNo,				//送り状番号
					SearchClDeliNo,				//荷主管理番号
					SearchPickupWhCd,			//集荷倉庫CD
					SearchPurposeFG,			//目的フラグ
					SearchPlanDateStr,			//出荷予定日開始
					SearchShipDateStr,			//出荷実績日開始
					SearchSPPlanDateStr,		//着日指定開始
					SearchSPDateStr,			//着日実績開始
					
					SearchPlanDateEnd,			//出荷予定日終了
					SearchShipDateEnd,			//出荷実績日終了
					SearchSPPlanDateEnd,		//着日指定終了
					SearchSPDateEnd,			//着日実績終了
					
					SearchTotalWeightMin,		//荷物重量(kg)最小
					SearchTotalSizeMin,			//荷物サイズ最小
					SearchTotalQtyMin,			//個口数最小
					
					SearchTotalWeightMax,		//荷物重量(kg)最大
					SearchTotalSizeMax,			//荷物サイズ最大
					SearchTotalQtyMax,			//個口数最大
					
					SearchDeliveryTypeCd01,		//運送タイプ01
					SearchDeliveryTypeCd02,		//運送タイプ02
					SearchDeliveryTypeCd03,		//運送タイプ03
					SearchDeliveryTypeCd04,		//運送タイプ04
					SearchDeliveryTypeCd05,		//運送タイプ05
					
					SearchCodFG,				//代引区分
					SearchCodPayTotalMin,		//代引収受金額合計最小
					SearchCodPayTotalMax,		//代引収受金額合計最大
					
					SearchChildrenFG,			//子伝票区分
					SearchParentOkuriNo,		//親伝票番号
					
					SearchNiokuriCd,			//荷送人CD
					SearchNiokuriDepartmentCd,	//荷送人部署CD
					SearchNiokuriName,			//荷送人名称
					SearchNiokuriPost,			//荷送人郵便番号
					SearchNiokuriAdd,			//荷送人住所
					SearchNioKuriTel,			//荷送人Tel
					SearchNioKuriFax,			//荷送人Fax
					SearchNioKuriMail,			//荷送人Mail
					SearchNiokuriMunicCd,		//荷送人市区町村CD
					
					SearchDeliCd,				//届先CD
					SearchClDeliCd,				//荷主届先CD
					SearchDeliDepartmentCd,		//届先部署CD
					SearchDeliName,				//届先名称
					SearchDeliPost,				//届先郵便番号
					SearchDeliAdd,				//届先住所
					SearchDeliTel,				//届先Tel
					SearchDeliFax,				//届先Fax
					SearchDeliMail,				//届先Mail
					SearchDeliMunicCd,			//届先市区町村CD
					
					SearchCom,					//コメント
					SearchStatus,				//運送ステータス
					
					SearchFeeFixFG,				//運賃確定フラグ
					SearchReceiptStampFG,		//受領印フラグ
					SearchInvoiceStatus,		//請求ステータス
					
					SearchWithOutTaxTotalMin,	//税別運賃合計最小
					SearchTotalFeeMin,			//税込運賃合計最小
					SearchFeeFixDateStr,		//運賃確定日時開始
					SearchReceiptStampDateStr,	//受領印日時開始
					SearchEntryDateStr,			//登録日開始
					SearchUpdateDateStr,		//更新日開始
					
					SearchWithOutTaxTotalMax,	//税別運賃合計最大
					SearchTotalFeeMax,			//税込運賃合計最大
					SearchFeeFixDateEnd,		//運賃確定日時終了
					SearchReceiptStampDateEnd,	//受領印日時終了
					SearchEntryDateEnd,			//登録日終了
					SearchUpdateDateEnd,		//更新日終了
					
					SearchEntryUser,			//登録者
					SearchUpdateUser,			//更新者
					SearchEntryPG,				//登録プログラム
					SearchUpdatePG,				//更新プログラム
					SearchUseFeeBasePtCd,		//運転計算タリフ
					SearchWmsStatus,			//倉庫出荷ステータス
					SearchWmsShipDateStr,		//倉庫出荷日時開始
					SearchWmsShipDateEnd,		//倉庫出荷日時終了
					SearchCourseGpCd,			//配車コースグループコード
					SearchCourseCD,				//配車コースコード
					SearchCourseCDEda,			//配車コースコード枝番
					SearchPitGrp,				//荷物払出ピットグループ
					SearchPit,					//荷物払出ピット
					
					SearchMsItemCd,				//商品CD
					SearchMsItemName,			//商品名
					
					SearchClItemCd,				//荷主商品CD
					
					SearchMsCategoryCd,			//カテゴリCD
					SearchMsCategoryName,		//カテゴリ名
					SearchMsTildFG,				//温度区分
					SearchMsTildName,			//温度区分名
					
					SearchMsLot,				//ロット指定
					SearchMsExpDateStr,			//賞味期限指定開始
					SearchMsExpDateEnd,			//賞味期限指定終了
					SearchMsPackingType,		//荷姿タイプ
					AllSearch);
		
		return OkuriHdRt;
	}
}