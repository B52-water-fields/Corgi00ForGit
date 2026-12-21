import java.awt.Desktop;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;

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

public class WT100_OkuriHd_00_Search{
    static int SetX;
    static int SetY;
    static boolean RenewFg;

    static boolean MsViewMode;
    
    static final int ColSearchInvoiceWHCD		= (int) 0;
    static final int ColSearchClGpCD				= (int) 1;
    static final int ColSearchClCd				= (int) 2;
    static final int ColSearchOkuriNo				= (int) 3;
    static final int ColSearchClDeliNo			= (int) 4;
    static final int ColSearchPickupWhCd			= (int) 5;
    static final int ColSearchPurposeFG			= (int) 6;
    static final int ColSearchPlanDateStr		= (int) 7;
    static final int ColSearchPlanDateEnd		= (int) 8;
    static final int ColSearchShipDateStr		= (int) 9;
    static final int ColSearchShipDateEnd		= (int)10;
    static final int ColSearchSPPlanDateStr		= (int)11;
    static final int ColSearchSPPlanDateEnd		= (int)12;
    static final int ColSearchSPDateStr			= (int)13;
    static final int ColSearchSPDateEnd			= (int)14;
    static final int ColSearchWmsShipDateStr		= (int)15;
    static final int ColSearchWmsShipDateEnd		= (int)16;

    static final int ColSearchDeliCd				= (int)17;
    static final int ColSearchClDeliCd			= (int)18;
    static final int ColSearchDeliName			= (int)19;
    static final int ColSearchDeliPost			= (int)20;
    static final int ColSearchDeliAdd				= (int)21;
    static final int ColSearchDeliTel				= (int)22;
    static final int ColSearchNiokuriCd			= (int)23;
    static final int ColSearchNiokuriName		= (int)24;
    static final int ColSearchStatus				= (int)25;
    static final int ColSearchWmsStatus			= (int)26;
    static final int ColSearchCom					= (int)27;

    static final int ColSearchDeliveryTypeCd01	= (int)28;
    static final int ColSearchCodFG				= (int)29;
    static final int ColSearchCodPayTotalMin		= (int)30;
    static final int ColSearchCodPayTotalMax		= (int)31;
    static final int ColSearchTotalQtyMin		= (int)32;
    static final int ColSearchTotalQtyMax		= (int)33;
    static final int ColSearchTotalWeightMin		= (int)34;
    static final int ColSearchTotalWeightMax		= (int)35;
    static final int ColSearchTotalSizeMin		= (int)36;
    static final int ColSearchTotalSizeMax		= (int)37;
    static final int ColSearchMsItemCd			= (int)38;
    static final int ColSearchClItemCd			= (int)39;
    static final int ColSearchMsItemName			= (int)40;
    static final int ColSearchMsLot				= (int)41;
    static final int ColSearchMsExpDateStr		= (int)42;
    static final int ColSearchMsExpDateEnd		= (int)43;

    public static void OkuriHdSearch(int x,int y) {
        A00000_Main.LoginCheck();
        if(0==SetX) {SetX=100;}
        if(0==SetY) {SetY=100;}
        if(x==0) {x=SetX;}
        if(y==0) {y=SetY;}
        RenewFg = false;
        MsViewMode = false;

        final JFrame main_fm = B100_FrameParts.FrameCreate(x,y,1200,800,"Corgi00送り状検索　WT100_OkuriHd_00_Search","SP");
        JLabel userinfo = B100_FrameParts.UserInfo();
        JButton exit_btn = B100_FrameParts.ExitBtn();
        main_fm.add(userinfo);
        main_fm.add(exit_btn);
        
        JButton SnapshotBtn = B100_FrameParts.SnapshotBtn();
        main_fm.add(SnapshotBtn);
        //スナップショットボタン押下時の挙動
        SnapshotBtn.addActionListener(new AbstractAction(){
        	public void actionPerformed(ActionEvent e){
        		B100_Snapshot.Snapshot(SnapshotBtn,"Corgi00送り状検索.png");
        	}
        });

        //検索条件パネル
        JPanel PN_Search = B100_FrameParts.JPanelSet(10,40,1160,325,"White");
        JLabel PN_SearchLabel = B100_FrameParts.JLabelSet(0,0,100,20,"検索条件",11,0);
        
        Object[][] DefinitionRt	= T100_OkuriHdRt.DefinitionRt();

        /**********************************************************************
         * 左列：伝票・日付基本情報
         **********************************************************************/
        JLabel LB_SearchInvoiceWHCD  = B100_FrameParts.JLabelSet(  0, 25,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchInvoiceWHCD][5]		+":",11,1);
        JLabel LB_SearchClCd         = B100_FrameParts.JLabelSet(  0, 50,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClCd][5]				+":",11,1);
        JLabel LB_SearchClGpCD       = B100_FrameParts.JLabelSet(  0, 75,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClGpCD][5]				+":",10,1);
        JLabel LB_SearchOkuriNo      = B100_FrameParts.JLabelSet(  0,100,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchOkuriNo][5]			+":",11,1);
        JLabel LB_SearchClDeliNo     = B100_FrameParts.JLabelSet(  0,125,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClDeliNo][5]			+":",10,1);
        JLabel LB_SearchPickupWhCd   = B100_FrameParts.JLabelSet(  0,150,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchPickupWhCd][5]			+":",11,1);
        JLabel LB_SearchPurposeFG    = B100_FrameParts.JLabelSet(  0,175,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchPurposeFG][5]			+":",11,1);
        JLabel LB_SearchPlanDate     = B100_FrameParts.JLabelSet(  0,200,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchPlanDateStr][5]		+":",11,1);
        JLabel LB_SearchShipDate     = B100_FrameParts.JLabelSet(  0,225,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchShipDateStr][5]		+":",11,1);
        JLabel LB_SearchSPPlanDate   = B100_FrameParts.JLabelSet(  0,250,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchSPPlanDateStr][5]		+":",11,1);
        JLabel LB_SearchSPDate       = B100_FrameParts.JLabelSet(  0,275,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchSPDateStr][5]			+":",11,1);
        JLabel LB_SearchWmsShipDate  = B100_FrameParts.JLabelSet(  0,300,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchWmsShipDateStr][5]	+":",11,1);

        final JComboBox TB_SearchInvoiceWHCD = B100_FrameParts.JComboBoxSet(100, 25,240,20,B100_DefaultVariable.SearchWhList[0],11);
        final JComboBox TB_SearchClCd        = B100_FrameParts.JComboBoxSet(100, 50,240,20,B100_DefaultVariable.SearchClList[0],11);
        final JComboBox TB_SearchClGpCD      = B100_FrameParts.JComboBoxSet(100, 75,240,20,B100_DefaultVariable.SearchClGpList[0],11);
        final JTextField TB_SearchOkuriNo    = B100_FrameParts.JTextFieldSet(100,100,100,20,"",11,0);
        final JTextField TB_SearchClDeliNo   = B100_FrameParts.JTextFieldSet(100,125,100,20,"",11,0);
        final JComboBox TB_SearchPickupWhCd  = B100_FrameParts.JComboBoxSet(100,150,240,20,B100_DefaultVariable.SearchWhList[0],11);
        final JComboBox TB_SearchPurposeFG   = B100_FrameParts.JComboBoxSet(100,175,100,20,B100_DefaultVariable.SearchPurposeList[0],11);
        final JFormattedTextField TB_SearchPlanDateStr   = B100_FrameParts.JFormattedTextFieldSet(100,200,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchPlanDateEnd   = B100_FrameParts.JFormattedTextFieldSet(230,200,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchShipDateStr   = B100_FrameParts.JFormattedTextFieldSet(100,225,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchShipDateEnd   = B100_FrameParts.JFormattedTextFieldSet(230,225,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchSPPlanDateStr = B100_FrameParts.JFormattedTextFieldSet(100,250,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchSPPlanDateEnd = B100_FrameParts.JFormattedTextFieldSet(230,250,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchSPDateStr     = B100_FrameParts.JFormattedTextFieldSet(100,275,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchSPDateEnd     = B100_FrameParts.JFormattedTextFieldSet(230,275,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchWmsShipDateStr= B100_FrameParts.JFormattedTextFieldSet(100,300,70,20,"",11,0,"YYYY/MM/DD");
    	final JFormattedTextField TB_SearchWmsShipDateEnd= B100_FrameParts.JFormattedTextFieldSet(230,300,70,20,"",11,0,"YYYY/MM/DD");

        JLabel LB2_SearchOkuriNo    = B100_FrameParts.JLabelSet(200,100,40,20,B100_DefaultVariable.SearchExact ,10,0);
        JLabel LB2_SearchClDeliNo   = B100_FrameParts.JLabelSet(200,125,40,20,B100_DefaultVariable.SearchExact ,10,0);
        JLabel LB2_SearchPlanDate   = B100_FrameParts.JLabelSet(210,200,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchShipDate   = B100_FrameParts.JLabelSet(210,225,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchSPPlanDate = B100_FrameParts.JLabelSet(210,250,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchSPDate     = B100_FrameParts.JLabelSet(210,275,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchWmsShipDate= B100_FrameParts.JLabelSet(210,300,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        
        /**********************************************************************
         * 中列：届先・荷送人・ステータス
         **********************************************************************/
        JLabel LB_SearchDeliCd       = B100_FrameParts.JLabelSet(340, 25,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliCd][5]			+":",11,1);
        JLabel LB_SearchClDeliCd     = B100_FrameParts.JLabelSet(340, 50,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClDeliCd][5]		+":",10,1);
        JLabel LB_SearchDeliName     = B100_FrameParts.JLabelSet(340, 75,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliName][5]		+":",11,1);
        JLabel LB_SearchDeliPost     = B100_FrameParts.JLabelSet(340,100,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliPost][5]		+":",11,1);
        JLabel LB_SearchDeliAdd      = B100_FrameParts.JLabelSet(340,125,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliAdd][5]		+":",11,1);
        JLabel LB_SearchDeliTel      = B100_FrameParts.JLabelSet(340,150,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliTel][5]		+":",11,1);
        JLabel LB_SearchNiokuriCd    = B100_FrameParts.JLabelSet(340,175,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchNiokuriCd][5]		+":",10,1);
        JLabel LB_SearchNiokuriName  = B100_FrameParts.JLabelSet(340,200,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchNiokuriName][5]	+":",11,1);
        JLabel LB_SearchStatus       = B100_FrameParts.JLabelSet(340,225,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchStatus][5]			+":",11,1);
        JLabel LB_SearchWmsStatus    = B100_FrameParts.JLabelSet(340,250,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchWmsStatus][5]		+":",10,1);
        JLabel LB_SearchCom          = B100_FrameParts.JLabelSet(340,275,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchCom][5]				+":",11,1);

        final JTextField TB_SearchDeliCd      = B100_FrameParts.JTextFieldSet(440, 25,100,20,"",11,0);
        final JTextField TB_SearchClDeliCd    = B100_FrameParts.JTextFieldSet(440, 50,100,20,"",11,0);
        final JTextField TB_SearchDeliName    = B100_FrameParts.JTextFieldSet(440, 75,100,20,"",11,0);
        final JTextField TB_SearchDeliPost    = B100_FrameParts.JTextFieldSet(440,100,100,20,"",11,0);
        final JTextField TB_SearchDeliAdd     = B100_FrameParts.JTextFieldSet(440,125,100,20,"",11,0);
        final JTextField TB_SearchDeliTel     = B100_FrameParts.JTextFieldSet(440,150,100,20,"",11,0);
        final JTextField TB_SearchNiokuriCd   = B100_FrameParts.JTextFieldSet(440,175,100,20,"",11,0);
        final JTextField TB_SearchNiokuriName = B100_FrameParts.JTextFieldSet(440,200,100,20,"",11,0);
        final JComboBox TB_SearchStatus       = B100_FrameParts.JComboBoxSet( 440,225,100,20,B100_DefaultVariable.SearchStatusList[0],11);
        final JComboBox TB_SearchWmsStatus    = B100_FrameParts.JComboBoxSet(	440,250,100,20,B100_DefaultVariable.SearchWmsStatusList[0],11);
        final JTextField TB_SearchCom         = B100_FrameParts.JTextFieldSet(440,275,100,20,"",11,0);

        JLabel LB2_SearchDeliCd      = B100_FrameParts.JLabelSet(540, 25,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchClDeliCd    = B100_FrameParts.JLabelSet(540, 50,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchDeliName    = B100_FrameParts.JLabelSet(540, 75,40,20,B100_DefaultVariable.SearchPartial,10,0);
        JLabel LB2_SearchDeliPost    = B100_FrameParts.JLabelSet(540,100,40,20,B100_DefaultVariable.SearchPrefix,10,0);
        JLabel LB2_SearchDeliAdd     = B100_FrameParts.JLabelSet(540,125,40,20,B100_DefaultVariable.SearchPartial,10,0);
        JLabel LB2_SearchDeliTel     = B100_FrameParts.JLabelSet(540,150,40,20,B100_DefaultVariable.SearchPartial,10,0);
        JLabel LB2_SearchNiokuriCd   = B100_FrameParts.JLabelSet(540,175,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchNiokuriName = B100_FrameParts.JLabelSet(540,200,40,20,B100_DefaultVariable.SearchPartial,10,0);
        JLabel LB2_SearchCom         = B100_FrameParts.JLabelSet(540,275,40,20,B100_DefaultVariable.SearchPartial,10,0);

        /**********************************************************************
         * 右列：運送条件・物量・商品明細条件
         **********************************************************************/
        JLabel LB_SearchDeliveryType = B100_FrameParts.JLabelSet(680, 25,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchDeliveryTypeCd01][5]	+":",11,1);
        JLabel LB_SearchCodFG        = B100_FrameParts.JLabelSet(680, 50,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchCodFG][5]				+":",11,1);
        JLabel LB_SearchCodPayTotal  = B100_FrameParts.JLabelSet(680, 75,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchCodPayTotalMin][5]	+":",11,1);
        JLabel LB_SearchTotalQty     = B100_FrameParts.JLabelSet(680,100,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchTotalQtyMin][5]		+":",11,1);
        JLabel LB_SearchTotalWeight  = B100_FrameParts.JLabelSet(680,125,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchTotalWeightMin][5]	+":",10,1);
        JLabel LB_SearchTotalSize    = B100_FrameParts.JLabelSet(680,150,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchTotalSizeMin][5]		+":",11,1);
        JLabel LB_SearchMsItemCd     = B100_FrameParts.JLabelSet(680,175,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchMsItemCd][5]			+":",11,1);
        JLabel LB_SearchClItemCd     = B100_FrameParts.JLabelSet(680,200,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchClItemCd][5]			+":",10,1);
        JLabel LB_SearchMsItemName   = B100_FrameParts.JLabelSet(680,225,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchMsItemName][5]			+":",11,1);
        JLabel LB_SearchMsLot        = B100_FrameParts.JLabelSet(680,250,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchMsLot][5]				+":",11,1);
        JLabel LB_SearchMsExpDate    = B100_FrameParts.JLabelSet(680,275,100,20,(String)DefinitionRt[T100_OkuriHdRt.ColSearchMsExpDateStr][5]		+":",11,1);

        final JComboBox TB_SearchDeliveryTypeCd01 = B100_FrameParts.JComboBoxSet(780, 25,170,20,B100_DefaultVariable.SearchDeliveryType01[0],11);
        final JComboBox TB_SearchCodFG            = B100_FrameParts.JComboBoxSet(780, 50,170,20,B100_DefaultVariable.SearchCODList[0],11);
        final JFormattedTextField TB_SearchCodPayTotalMin = B100_FrameParts.JFormattedTextFieldSet(780, 75,70,20,"",11,1,"#,###");
        final JFormattedTextField TB_SearchCodPayTotalMax = B100_FrameParts.JFormattedTextFieldSet(910, 75,70,20,"",11,1,"#,###");
        final JFormattedTextField TB_SearchTotalQtyMin    = B100_FrameParts.JFormattedTextFieldSet(780,100,70,20,"",11,1,"#,###");
        final JFormattedTextField TB_SearchTotalQtyMax    = B100_FrameParts.JFormattedTextFieldSet(910,100,70,20,"",11,1,"#,###");
        final JFormattedTextField TB_SearchTotalWeightMin = B100_FrameParts.JFormattedTextFieldSet(780,125,70,20,"",11,1,"#,###.##");
        final JFormattedTextField TB_SearchTotalWeightMax = B100_FrameParts.JFormattedTextFieldSet(910,125,70,20,"",11,1,"#,###.##");
        final JFormattedTextField TB_SearchTotalSizeMin   = B100_FrameParts.JFormattedTextFieldSet(780,150,70,20,"",11,1,"#,###.##");
        final JFormattedTextField TB_SearchTotalSizeMax   = B100_FrameParts.JFormattedTextFieldSet(910,150,70,20,"",11,1,"#,###.##");
        final JTextField TB_SearchMsItemCd   = B100_FrameParts.JTextFieldSet(780,175,100,20,"",11,0);
        final JTextField TB_SearchClItemCd   = B100_FrameParts.JTextFieldSet(780,200,100,20,"",11,0);
        final JTextField TB_SearchMsItemName = B100_FrameParts.JTextFieldSet(780,225,100,20,"",11,0);
        final JTextField TB_SearchMsLot      = B100_FrameParts.JTextFieldSet(780,250,100,20,"",11,0);
        final JFormattedTextField TB_SearchMsExpDateStr = B100_FrameParts.JFormattedTextFieldSet(780,275,70,20,"",11,0,"YYYY/MM/DD");
        final JFormattedTextField TB_SearchMsExpDateEnd = B100_FrameParts.JFormattedTextFieldSet(910,275,70,20,"",11,0,"YYYY/MM/DD");

        JLabel LB2_SearchCodPayTotal  = B100_FrameParts.JLabelSet(870, 75,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchTotalQty     = B100_FrameParts.JLabelSet(870,100,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchTotalWeight  = B100_FrameParts.JLabelSet(870,125,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchTotalSize    = B100_FrameParts.JLabelSet(870,150,20,20,B100_DefaultVariable.SearchFromTo,10,2);
        JLabel LB2_SearchMsItemCd     = B100_FrameParts.JLabelSet(880,175,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchClItemCd     = B100_FrameParts.JLabelSet(880,200,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchMsItemName   = B100_FrameParts.JLabelSet(880,225,40,20,B100_DefaultVariable.SearchPartial,10,0);
        JLabel LB2_SearchMsLot        = B100_FrameParts.JLabelSet(880,250,40,20,B100_DefaultVariable.SearchExact,10,0);
        JLabel LB2_SearchMsExpDate    = B100_FrameParts.JLabelSet(890,275,20,20,B100_DefaultVariable.SearchFromTo,10,2);

        
        //現在ログイン中の倉庫・荷主を初期選択
        TB_SearchInvoiceWHCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
        TB_SearchClCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClList[1],A00000_Main.ClCd,true));
        TB_SearchClGpCD.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchClGpList[1],A00000_Main.ClGp,true));
        TB_SearchPickupWhCd.setSelectedIndex(B100_ArrayListControl.ArryListGetRow(B100_DefaultVariable.SearchWhList[1],A00000_Main.ClWh,true));
        
        TB_SearchInvoiceWHCD.setEnabled(false);
        TB_SearchClCd.setEnabled(false);
        TB_SearchClGpCD.setEnabled(false);
        TB_SearchPickupWhCd.setEnabled(false);
        
        //予定日進む戻るボタン
        JButton SearchPlanDateStrAfterBtn   	= B100_FrameParts.BtnSet(170,200,40,10,"▲",6);
        JButton SearchPlanDateEndAfterBtn   	= B100_FrameParts.BtnSet(300,200,40,10,"▲",6);
        JButton SearchShipDateStrAfterBtn   	= B100_FrameParts.BtnSet(170,225,40,10,"▲",6);
        JButton SearchShipDateEndAfterBtn   	= B100_FrameParts.BtnSet(300,225,40,10,"▲",6);
        JButton SearchSPPlanDateStrAfterBtn 	= B100_FrameParts.BtnSet(170,250,40,10,"▲",6);
        JButton SearchSPPlanDateEndAfterBtn 	= B100_FrameParts.BtnSet(300,250,40,10,"▲",6);
        JButton SearchSPDateStrAfterBtn     	= B100_FrameParts.BtnSet(170,275,40,10,"▲",6);
        JButton SearchSPDateEndAfterBtn     	= B100_FrameParts.BtnSet(300,275,40,10,"▲",6);
        JButton SearchWmsShipDateStrAfterBtn	= B100_FrameParts.BtnSet(170,300,40,10,"▲",6);
        JButton SearchWmsShipDateEndAfterBtn	= B100_FrameParts.BtnSet(300,300,40,10,"▲",6);
        JButton SearchMsExpDateStrAfterBtn  	= B100_FrameParts.BtnSet(850,275,40,10,"▲",6);
        JButton SearchMsExpDateEndAfterBtn  	= B100_FrameParts.BtnSet(980,275,40,10,"▲",6);
    	
        JButton SearchPlanDateStrBeforeBtn   	= B100_FrameParts.BtnSet(170,210,40,10,"▼",6);
        JButton SearchPlanDateEndBeforeBtn   	= B100_FrameParts.BtnSet(300,210,40,10,"▼",6);
        JButton SearchShipDateStrBeforeBtn   	= B100_FrameParts.BtnSet(170,235,40,10,"▼",6);
        JButton SearchShipDateEndBeforeBtn   	= B100_FrameParts.BtnSet(300,235,40,10,"▼",6);
        JButton SearchSPPlanDateStrBeforeBtn 	= B100_FrameParts.BtnSet(170,260,40,10,"▼",6);
        JButton SearchSPPlanDateEndBeforeBtn 	= B100_FrameParts.BtnSet(300,260,40,10,"▼",6);
        JButton SearchSPDateStrBeforeBtn     	= B100_FrameParts.BtnSet(170,285,40,10,"▼",6);
        JButton SearchSPDateEndBeforeBtn     	= B100_FrameParts.BtnSet(300,285,40,10,"▼",6);
        JButton SearchWmsShipDateStrBeforeBtn	= B100_FrameParts.BtnSet(170,310,40,10,"▼",6);
        JButton SearchWmsShipDateEndBeforeBtn	= B100_FrameParts.BtnSet(300,310,40,10,"▼",6);
        JButton SearchMsExpDateStrBeforeBtn  	= B100_FrameParts.BtnSet(850,285,40,10,"▼",6);
        JButton SearchMsExpDateEndBeforeBtn  	= B100_FrameParts.BtnSet(980,285,40,10,"▼",6);
        
        PN_Search.add(SearchPlanDateStrAfterBtn);
        PN_Search.add(SearchPlanDateEndAfterBtn);
        PN_Search.add(SearchShipDateStrAfterBtn);
        PN_Search.add(SearchShipDateEndAfterBtn);
        PN_Search.add(SearchSPPlanDateStrAfterBtn);
        PN_Search.add(SearchSPPlanDateEndAfterBtn);
        PN_Search.add(SearchSPDateStrAfterBtn);
        PN_Search.add(SearchSPDateEndAfterBtn);
        PN_Search.add(SearchWmsShipDateStrAfterBtn);
        PN_Search.add(SearchWmsShipDateEndAfterBtn);
        PN_Search.add(SearchMsExpDateStrAfterBtn);
        PN_Search.add(SearchMsExpDateEndAfterBtn);
    	
        PN_Search.add(SearchPlanDateStrBeforeBtn);
        PN_Search.add(SearchPlanDateEndBeforeBtn);
        PN_Search.add(SearchShipDateStrBeforeBtn);
        PN_Search.add(SearchShipDateEndBeforeBtn);
        PN_Search.add(SearchSPPlanDateStrBeforeBtn);
        PN_Search.add(SearchSPPlanDateEndBeforeBtn);
        PN_Search.add(SearchSPDateStrBeforeBtn);
        PN_Search.add(SearchSPDateEndBeforeBtn);
        PN_Search.add(SearchWmsShipDateStrBeforeBtn);
        PN_Search.add(SearchWmsShipDateEndBeforeBtn);
        PN_Search.add(SearchMsExpDateStrBeforeBtn);
        PN_Search.add(SearchMsExpDateEndBeforeBtn);
        
        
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
        SearchShipDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchShipDateStr);
			}
		});
        SearchShipDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchShipDateEnd);
			}
		});
        SearchSPPlanDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchSPPlanDateStr);
			}
		});
        SearchSPPlanDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchSPPlanDateEnd);
			}
		});
        SearchSPDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchSPDateStr);
			}
		});
        SearchSPDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchSPDateEnd);
			}
		});
        SearchWmsShipDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchWmsShipDateStr);
			}
		});
        SearchWmsShipDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchWmsShipDateEnd);
			}
		});
        SearchMsExpDateStrAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchMsExpDateStr);
			}
		});
        SearchMsExpDateEndAfterBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.AfterDateSet(TB_SearchMsExpDateEnd);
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
        SearchShipDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchShipDateStr);
			}
		});
        SearchShipDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchShipDateEnd);
			}
		});
        SearchSPPlanDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchSPPlanDateStr);
			}
		});
        SearchSPPlanDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchSPPlanDateEnd);
			}
		});
        SearchSPDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchSPDateStr);
			}
		});
        SearchSPDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchSPDateEnd);
			}
		});
        SearchWmsShipDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchWmsShipDateStr);
			}
		});
        SearchWmsShipDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchWmsShipDateEnd);
			}
		});
        SearchMsExpDateStrBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchMsExpDateStr);
			}
		});
        SearchMsExpDateEndBeforeBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				B100_DateTimeControl.BeforeDateSet(TB_SearchMsExpDateEnd);
			}
		});

        //検索・条件クリア
        JButton SearchBtn       = B100_FrameParts.BtnSet(1050,275,100,20,"検索",11);
        JButton SearchCrearBtn  = B100_FrameParts.BtnSet(1050, 25,100,20,"条件クリア",10);

        //パネルへ追加
        PN_Search.add(PN_SearchLabel);
        PN_Search.add(LB_SearchInvoiceWHCD); PN_Search.add(TB_SearchInvoiceWHCD);
        PN_Search.add(LB_SearchClCd); PN_Search.add(TB_SearchClCd);
        PN_Search.add(LB_SearchClGpCD); PN_Search.add(TB_SearchClGpCD);
        PN_Search.add(LB_SearchOkuriNo); PN_Search.add(TB_SearchOkuriNo); PN_Search.add(LB2_SearchOkuriNo);
        PN_Search.add(LB_SearchClDeliNo); PN_Search.add(TB_SearchClDeliNo); PN_Search.add(LB2_SearchClDeliNo);
        PN_Search.add(LB_SearchPickupWhCd); PN_Search.add(TB_SearchPickupWhCd);
        PN_Search.add(LB_SearchPurposeFG); PN_Search.add(TB_SearchPurposeFG);
        PN_Search.add(LB_SearchPlanDate); PN_Search.add(TB_SearchPlanDateStr); PN_Search.add(LB2_SearchPlanDate); PN_Search.add(TB_SearchPlanDateEnd);
        PN_Search.add(LB_SearchShipDate); PN_Search.add(TB_SearchShipDateStr); PN_Search.add(LB2_SearchShipDate); PN_Search.add(TB_SearchShipDateEnd);
        PN_Search.add(LB_SearchSPPlanDate); PN_Search.add(TB_SearchSPPlanDateStr); PN_Search.add(LB2_SearchSPPlanDate); PN_Search.add(TB_SearchSPPlanDateEnd);
        PN_Search.add(LB_SearchSPDate); PN_Search.add(TB_SearchSPDateStr); PN_Search.add(LB2_SearchSPDate); PN_Search.add(TB_SearchSPDateEnd);
        PN_Search.add(LB_SearchWmsShipDate); PN_Search.add(LB2_SearchWmsShipDate);
        PN_Search.add(TB_SearchWmsShipDateStr);PN_Search.add(TB_SearchWmsShipDateEnd);

        PN_Search.add(LB_SearchDeliCd); PN_Search.add(TB_SearchDeliCd); PN_Search.add(LB2_SearchDeliCd);
        PN_Search.add(LB_SearchClDeliCd); PN_Search.add(TB_SearchClDeliCd); PN_Search.add(LB2_SearchClDeliCd);
        PN_Search.add(LB_SearchDeliName); PN_Search.add(TB_SearchDeliName); PN_Search.add(LB2_SearchDeliName);
        PN_Search.add(LB_SearchDeliPost); PN_Search.add(TB_SearchDeliPost); PN_Search.add(LB2_SearchDeliPost);
        PN_Search.add(LB_SearchDeliAdd); PN_Search.add(TB_SearchDeliAdd); PN_Search.add(LB2_SearchDeliAdd);
        PN_Search.add(LB_SearchDeliTel); PN_Search.add(TB_SearchDeliTel); PN_Search.add(LB2_SearchDeliTel);
        PN_Search.add(LB_SearchNiokuriCd); PN_Search.add(TB_SearchNiokuriCd); PN_Search.add(LB2_SearchNiokuriCd);
        PN_Search.add(LB_SearchNiokuriName); PN_Search.add(TB_SearchNiokuriName); PN_Search.add(LB2_SearchNiokuriName);
        PN_Search.add(LB_SearchStatus); PN_Search.add(TB_SearchStatus);
        PN_Search.add(LB_SearchWmsStatus); PN_Search.add(TB_SearchWmsStatus);
        PN_Search.add(LB_SearchCom); PN_Search.add(TB_SearchCom); PN_Search.add(LB2_SearchCom);

        PN_Search.add(LB_SearchDeliveryType); PN_Search.add(TB_SearchDeliveryTypeCd01);
        PN_Search.add(LB_SearchCodFG); PN_Search.add(TB_SearchCodFG);
        PN_Search.add(LB_SearchCodPayTotal); PN_Search.add(TB_SearchCodPayTotalMin); PN_Search.add(LB2_SearchCodPayTotal); PN_Search.add(TB_SearchCodPayTotalMax);
        PN_Search.add(LB_SearchTotalQty); PN_Search.add(TB_SearchTotalQtyMin); PN_Search.add(LB2_SearchTotalQty); PN_Search.add(TB_SearchTotalQtyMax);
        PN_Search.add(LB_SearchTotalWeight); PN_Search.add(TB_SearchTotalWeightMin); PN_Search.add(LB2_SearchTotalWeight); PN_Search.add(TB_SearchTotalWeightMax);
        PN_Search.add(LB_SearchTotalSize); PN_Search.add(TB_SearchTotalSizeMin); PN_Search.add(LB2_SearchTotalSize); PN_Search.add(TB_SearchTotalSizeMax);
        PN_Search.add(LB_SearchMsItemCd); PN_Search.add(TB_SearchMsItemCd); PN_Search.add(LB2_SearchMsItemCd);
        PN_Search.add(LB_SearchClItemCd); PN_Search.add(TB_SearchClItemCd); PN_Search.add(LB2_SearchClItemCd);
        PN_Search.add(LB_SearchMsItemName); PN_Search.add(TB_SearchMsItemName); PN_Search.add(LB2_SearchMsItemName);
        PN_Search.add(LB_SearchMsLot); PN_Search.add(TB_SearchMsLot); PN_Search.add(LB2_SearchMsLot);
        PN_Search.add(LB_SearchMsExpDate); PN_Search.add(TB_SearchMsExpDateStr); PN_Search.add(LB2_SearchMsExpDate); PN_Search.add(TB_SearchMsExpDateEnd);
        PN_Search.add(SearchBtn);
        PN_Search.add(SearchCrearBtn);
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

        JScrollPane scpn01 = B100_FrameParts.JScrollPaneSet(10,375,1160,250,tb01);
        main_fm.add(scpn01);
        
        //CSVボタン
		JButton CsvBtn = B100_FrameParts.BtnSet(				 10,660,100,20,"ヘッダcsv出力"	,10);
		main_fm.add(CsvBtn);
		//明細付CSVボタン
		JButton MsCsvBtn = B100_FrameParts.BtnSet(				 10,685,100,20,"明細付csv出力"	,10);
		main_fm.add(MsCsvBtn);
        
		//Excel出力ボタン
		JButton ExcelBtn = B100_FrameParts.BtnSet(				130,660,100,20,"Excel出力"		,11);
		main_fm.add(ExcelBtn);
		//明細付Excel出力ボタン
		JButton MsExcelBtn = B100_FrameParts.BtnSet(			130,685,100,20,"明細Excel出力"	,9);
		main_fm.add(MsExcelBtn);
		
		//明細表示ボタン
		JButton MsViewBtn = B100_FrameParts.BtnSet(			250,660,100,20,"詳細表示"		,11);
		main_fm.add(MsViewBtn);
		
		//新規登録ボタン
		JButton CreateBtn = B100_FrameParts.BtnSet(			370,660,100,20,"新規登録"		,11);
		main_fm.add(CreateBtn);
		//一括新規ボタン
		JButton SomeCreateBtn = B100_FrameParts.BtnSet(		370,685,100,20,"予定一括新規"	,9);
		main_fm.add(SomeCreateBtn);
		
		JLabel LB_Cancel 		= B100_FrameParts.JLabelSet(	490,635,100,20,"チェック行を"	,10,2);
		JButton CancelBtn 		= B100_FrameParts.BtnSet(		490,660,100,20,"キャンセル"		, 9);
		JButton OnHoldBtn 		= B100_FrameParts.BtnSet(		490,685,100,20,"保留"			,11);
		JButton ReleaseHoldBtn 	= B100_FrameParts.BtnSet(		490,710,100,20,"保留解除"		,11);
		main_fm.add(LB_Cancel);
		main_fm.add(CancelBtn);
		main_fm.add(OnHoldBtn);
		main_fm.add(ReleaseHoldBtn);
		
		JLabel LB_ShipPlovision 		= B100_FrameParts.JLabelSet(	610,635,100,20,"チェック行を"	,10,2);
		JButton ShipPlovisionBtn 		= B100_FrameParts.BtnSet(		610,660,100,20,"在庫引当"		, 9);
		JButton ShipPlovisionCanselBtn 	= B100_FrameParts.BtnSet(		610,685,100,20,"引当解除"		, 9);
		JButton ShipPlovisionFixBtn 	= B100_FrameParts.BtnSet(		610,710,100,20,"在庫引落"		, 9);
		
		main_fm.add(LB_ShipPlovision);
		main_fm.add(ShipPlovisionBtn);
		main_fm.add(ShipPlovisionCanselBtn);
		main_fm.add(ShipPlovisionFixBtn);
		
		JLabel LB_ShipPlovisionTotal 		= B100_FrameParts.JLabelSet(	730,635,100,20,"検索結果を"	,10,2);
		JButton ShipPlovisionTotalBtn 		= B100_FrameParts.BtnSet(		730,660,100,20,"在庫引当"		, 9);
		
		main_fm.add(LB_ShipPlovisionTotal);
		main_fm.add(ShipPlovisionTotalBtn);

        main_fm.setVisible(true);
        
        final Object[] OkuriMsSearchSubFm	= WT200_OkuriMsSearchSubFm.OkuriMsSearchSubFm(x+10,y+10,A00000_Main.ClCd,"","SP",false);
        
        final Object[][] SearchObject = new Object[44][4]; 
        SearchObject[ColSearchInvoiceWHCD][0]		= TB_SearchInvoiceWHCD;
        SearchObject[ColSearchClGpCD][0]				= TB_SearchClGpCD;
        SearchObject[ColSearchClCd][0]				= TB_SearchClCd;
        SearchObject[ColSearchOkuriNo][0]				= TB_SearchOkuriNo;
        SearchObject[ColSearchClDeliNo][0]			= TB_SearchClDeliNo;
        SearchObject[ColSearchPickupWhCd][0]			= TB_SearchPickupWhCd;
        SearchObject[ColSearchPurposeFG][0]			= TB_SearchPurposeFG;
        
        SearchObject[ColSearchPlanDateStr][0]		= TB_SearchPlanDateStr;
        SearchObject[ColSearchPlanDateEnd][0]		= TB_SearchPlanDateEnd;
        SearchObject[ColSearchShipDateStr][0]		= TB_SearchShipDateStr;
        SearchObject[ColSearchShipDateEnd][0]		= TB_SearchShipDateEnd;
        SearchObject[ColSearchSPPlanDateStr][0]		= TB_SearchSPPlanDateStr;
        SearchObject[ColSearchSPPlanDateEnd][0]		= TB_SearchSPPlanDateEnd;
        SearchObject[ColSearchSPDateStr][0]			= TB_SearchSPDateStr;
        SearchObject[ColSearchSPDateEnd][0]			= TB_SearchSPDateEnd;
        SearchObject[ColSearchWmsShipDateStr][0]		= TB_SearchWmsShipDateStr;
        SearchObject[ColSearchWmsShipDateEnd][0]		= TB_SearchWmsShipDateEnd;

        SearchObject[ColSearchDeliCd][0]				= TB_SearchDeliCd;
        SearchObject[ColSearchClDeliCd][0]			= TB_SearchClDeliCd;
        SearchObject[ColSearchDeliName][0]			= TB_SearchDeliName;
        SearchObject[ColSearchDeliPost][0]			= TB_SearchDeliPost;
        SearchObject[ColSearchDeliAdd][0]				= TB_SearchDeliAdd;
        SearchObject[ColSearchDeliTel][0]				= TB_SearchDeliTel;
        SearchObject[ColSearchNiokuriCd][0]			= TB_SearchNiokuriCd;
        SearchObject[ColSearchNiokuriName][0]		= TB_SearchNiokuriName;
        SearchObject[ColSearchStatus][0]				= TB_SearchStatus;
        SearchObject[ColSearchWmsStatus][0]			= TB_SearchWmsStatus;
        SearchObject[ColSearchCom][0]					= TB_SearchCom;

        SearchObject[ColSearchDeliveryTypeCd01][0]	= TB_SearchDeliveryTypeCd01;
        SearchObject[ColSearchCodFG][0]				= TB_SearchCodFG;
        SearchObject[ColSearchCodPayTotalMin][0]		= TB_SearchCodPayTotalMin;
        SearchObject[ColSearchCodPayTotalMax][0]		= TB_SearchCodPayTotalMax;
        SearchObject[ColSearchTotalQtyMin][0]		= TB_SearchTotalQtyMin;
        SearchObject[ColSearchTotalQtyMax][0]		= TB_SearchTotalQtyMax;
        SearchObject[ColSearchTotalWeightMin][0]		= TB_SearchTotalWeightMin;
        SearchObject[ColSearchTotalWeightMax][0]		= TB_SearchTotalWeightMax;
        SearchObject[ColSearchTotalSizeMin][0]		= TB_SearchTotalSizeMin;
        SearchObject[ColSearchTotalSizeMax][0]		= TB_SearchTotalSizeMax;
        SearchObject[ColSearchMsItemCd][0]			= TB_SearchMsItemCd;
        SearchObject[ColSearchClItemCd][0]			= TB_SearchClItemCd;
        SearchObject[ColSearchMsItemName][0]			= TB_SearchMsItemName;
        SearchObject[ColSearchMsLot][0]				= TB_SearchMsLot;
        SearchObject[ColSearchMsExpDateStr][0]		= TB_SearchMsExpDateStr;
        SearchObject[ColSearchMsExpDateEnd][0]		= TB_SearchMsExpDateEnd;
        
        SearchObject[ColSearchInvoiceWHCD][1]		= "JComboBox";
        SearchObject[ColSearchClGpCD][1]				= "JComboBox";
        SearchObject[ColSearchClCd][1]				= "JComboBox";
        SearchObject[ColSearchOkuriNo][1]				= "JTextField";
        SearchObject[ColSearchClDeliNo][1]			= "JTextField";
        SearchObject[ColSearchPickupWhCd][1]			= "JComboBox";
        SearchObject[ColSearchPurposeFG][1]			= "JComboBox";
        
        SearchObject[ColSearchPlanDateStr][1]		= "JFormattedTextField";
        SearchObject[ColSearchPlanDateEnd][1]		= "JFormattedTextField";
        SearchObject[ColSearchShipDateStr][1]		= "JFormattedTextField";
        SearchObject[ColSearchShipDateEnd][1]		= "JFormattedTextField";
        SearchObject[ColSearchSPPlanDateStr][1]		= "JFormattedTextField";
        SearchObject[ColSearchSPPlanDateEnd][1]		= "JFormattedTextField";
        SearchObject[ColSearchSPDateStr][1]			= "JFormattedTextField";
        SearchObject[ColSearchSPDateEnd][1]			= "JFormattedTextField";
        SearchObject[ColSearchWmsShipDateStr][1]		= "JFormattedTextField";
        SearchObject[ColSearchWmsShipDateEnd][1]		= "JFormattedTextField";

        SearchObject[ColSearchDeliCd][1]				= "JTextField";
        SearchObject[ColSearchClDeliCd][1]			= "JTextField";
        SearchObject[ColSearchDeliName][1]			= "JTextField";
        SearchObject[ColSearchDeliPost][1]			= "JTextField";
        SearchObject[ColSearchDeliAdd][1]				= "JTextField";
        SearchObject[ColSearchDeliTel][1]				= "JTextField";
        SearchObject[ColSearchNiokuriCd][1]			= "JTextField";
        SearchObject[ColSearchNiokuriName][1]		= "JTextField";
        SearchObject[ColSearchStatus][1]				= "JComboBox";
        SearchObject[ColSearchWmsStatus][1]			= "JComboBox";
        SearchObject[ColSearchCom][1]					= "JTextField";

        SearchObject[ColSearchDeliveryTypeCd01][1]	= "JComboBox";
        SearchObject[ColSearchCodFG][1]				= "JComboBox";
        SearchObject[ColSearchCodPayTotalMin][1]		= "JFormattedTextField";
        SearchObject[ColSearchCodPayTotalMax][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalQtyMin][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalQtyMax][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalWeightMin][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalWeightMax][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalSizeMin][1]		= "JFormattedTextField";
        SearchObject[ColSearchTotalSizeMax][1]		= "JFormattedTextField";
        SearchObject[ColSearchMsItemCd][1]			= "JTextField";
        SearchObject[ColSearchClItemCd][1]			= "JTextField";
        SearchObject[ColSearchMsItemName][1]			= "JTextField";
        SearchObject[ColSearchMsLot][1]				= "JTextField";
        SearchObject[ColSearchMsExpDateStr][1]		= "JFormattedTextField";
        SearchObject[ColSearchMsExpDateEnd][1]		= "JFormattedTextField";
        
        SearchObject[ColSearchInvoiceWHCD][2]		= B100_DefaultVariable.SearchWhList[1];
        SearchObject[ColSearchClGpCD][2]				= B100_DefaultVariable.SearchClGpList[1];
        SearchObject[ColSearchClCd][2]				= B100_DefaultVariable.SearchClList[1];
        SearchObject[ColSearchOkuriNo][2]				= null;
        SearchObject[ColSearchClDeliNo][2]			= null;
        SearchObject[ColSearchPickupWhCd][2]			= B100_DefaultVariable.SearchWhList[1];
        SearchObject[ColSearchPurposeFG][2]			= B100_DefaultVariable.SearchPurposeList[1];
        
        SearchObject[ColSearchPlanDateStr][2]		= null;
        SearchObject[ColSearchPlanDateEnd][2]		= null;
        SearchObject[ColSearchShipDateStr][2]		= null;
        SearchObject[ColSearchShipDateEnd][2]		= null;
        SearchObject[ColSearchSPPlanDateStr][2]		= null;
        SearchObject[ColSearchSPPlanDateEnd][2]		= null;
        SearchObject[ColSearchSPDateStr][2]			= null;
        SearchObject[ColSearchSPDateEnd][2]			= null;
        SearchObject[ColSearchWmsShipDateStr][2]		= null;
        SearchObject[ColSearchWmsShipDateEnd][2]		= null;

        SearchObject[ColSearchDeliCd][2]				= null;
        SearchObject[ColSearchClDeliCd][2]			= null;
        SearchObject[ColSearchDeliName][2]			= null;
        SearchObject[ColSearchDeliPost][2]			= null;
        SearchObject[ColSearchDeliAdd][2]				= null;
        SearchObject[ColSearchDeliTel][2]				= null;
        SearchObject[ColSearchNiokuriCd][2]			= null;
        SearchObject[ColSearchNiokuriName][2]		= null;
        SearchObject[ColSearchStatus][2]				= B100_DefaultVariable.SearchStatusList[1];
        SearchObject[ColSearchWmsStatus][2]			= B100_DefaultVariable.SearchWmsStatusList[1];
        SearchObject[ColSearchCom][2]					= null;

        SearchObject[ColSearchDeliveryTypeCd01][2]	= B100_DefaultVariable.SearchDeliveryType01[1];
        SearchObject[ColSearchCodFG][2]				= B100_DefaultVariable.SearchCODList[1];
        SearchObject[ColSearchCodPayTotalMin][2]		= null;
        SearchObject[ColSearchCodPayTotalMax][2]		= null;
        SearchObject[ColSearchTotalQtyMin][2]		= null;
        SearchObject[ColSearchTotalQtyMax][2]		= null;
        SearchObject[ColSearchTotalWeightMin][2]		= null;
        SearchObject[ColSearchTotalWeightMax][2]		= null;
        SearchObject[ColSearchTotalSizeMin][2]		= null;
        SearchObject[ColSearchTotalSizeMax][2]		= null;
        SearchObject[ColSearchMsItemCd][2]			= null;
        SearchObject[ColSearchClItemCd][2]			= null;
        SearchObject[ColSearchMsItemName][2]			= null;
        SearchObject[ColSearchMsLot][2]				= null;
        SearchObject[ColSearchMsExpDateStr][2]		= null;
        SearchObject[ColSearchMsExpDateEnd][2]		= null;
        
        
        for(int i=0;i<SearchObject.length;i++) {
        	switch((String)SearchObject[i][1]) {
        		case "JComboBox":
        			SearchObject[i][3] = ((JComboBox)SearchObject[i][0]).getSelectedIndex();
        			break;
        		case "JTextField":
        			SearchObject[i][3] = ((JTextField)SearchObject[i][0]).getText();
        			break;
        		case "JFormattedTextField":
        			SearchObject[i][3] = ((JFormattedTextField)SearchObject[i][0]).getText();
        			break;
        		default	:
        			break;
        	}
        }
        
        RenewFg = true;
        /**********************************************************************
      	 *明細表示ボタン押下時
      	 **********************************************************************/
      	MsViewBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg && WT200_OkuriMsSearchSubFm.RenewFg) {
                	 RenewFg = false;
                	 WT200_OkuriMsSearchSubFm.RenewFg = false;
                	 ((JFrame)OkuriMsSearchSubFm[0]).setVisible(false);
                	 
                	 ((JFrame)OkuriMsSearchSubFm[0]).setVisible(true);
                	 MsViewMode = true;
                	 RenewFg = true;
                	 WT200_OkuriMsSearchSubFm.RenewFg = true;
                }
            }
      	});
      	//キャンセルボタン押下事の挙動
      	CancelBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	Tools100_OkuriCancel.OkuriCancel(TgtOkuriNo);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	//在庫引当ボタン押下時の挙動
      	ShipPlovisionBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    String TgtWhCd = A00000_Main.ClWh;
                    String TgtClCd = A00000_Main.ClCd;
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	WT100_ShipPlovision.ShipPlovision(TgtWhCd,TgtClCd,TgtOkuriNo);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	//在庫引当ボタン押下時の挙動
      	ShipPlovisionTotalBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    String TgtWhCd = A00000_Main.ClWh;
                    String TgtClCd = A00000_Main.ClCd;
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	WT100_ShipPlovision.ShipPlovision(TgtWhCd,TgtClCd,TgtOkuriNo);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	//引き当て解除ボタン押下時の挙動
      	ShipPlovisionCanselBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    String TgtWhCd = A00000_Main.ClWh;
                    String TgtClCd = A00000_Main.ClCd;
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	WT100_ShipPlovisionCancel.ShipPlovisionCancel(TgtWhCd,TgtClCd,TgtOkuriNo);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      //引落ボタン押下事の挙動
      	ShipPlovisionFixBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    String TgtWhCd = A00000_Main.ClWh;
                    String TgtClCd = A00000_Main.ClCd;
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	WT100_ShipPlovisionFix.ShipPlovisionFix(TgtWhCd,TgtClCd,TgtOkuriNo);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	//保留ボタン押下時の挙動
      	OnHoldBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	Tools100_OkuriOnHold.OkuriOnHold(TgtOkuriNo,false);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	//詳細画面Exitボタン押下時の挙動
      	((JButton)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtExitBtn]).addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    MsViewMode = false;
                    RenewFg = true;
                }
            }
      	});
      	
      	//保留解除ボタン押下時の挙動
      	ReleaseHoldBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    int RowCount = MainFmTableModel.getRowCount();
                    ArrayList<String> TgtOkuriNo = new ArrayList<String>();
                    for(int i=0;i<RowCount;i++) {
                        if((boolean)MainFmTableModel.getValueAt(i, 0)) {
                        	TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
                        }
                    }
                    
                    if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
                    	Tools100_OkuriOnHold.OkuriOnHold(TgtOkuriNo,true);
                    	SearchKick(SearchObject,MainFmTableModel,tb01);	//再検索
                    }
                    RenewFg = true;
                }
            }
      	});
      	
        /**********************************************************************
         * 検索ボタン押下時
         **********************************************************************/
        SearchBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    SearchKick(SearchObject,MainFmTableModel,tb01);
                    RenewFg = true;
                }
            }
        });

        /**********************************************************************
         * 条件クリア
         **********************************************************************/
        SearchCrearBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
                if(RenewFg) {
                    RenewFg = false;
                    
                    for(int i=0;i<SearchObject.length;i++) {
                    	switch((String)SearchObject[i][1]) {
                    		case "JComboBox":
                    			((JComboBox)SearchObject[i][0]).setSelectedIndex((int)SearchObject[i][3]);
                    			break;
                    		case "JTextField":
                    			((JTextField)SearchObject[i][0]).setText((String)SearchObject[i][3]);
                    			break;
                    		case "JFormattedTextField":
                    			((JTextField)SearchObject[i][0]).setText((String)SearchObject[i][3]);
                    			break;
                    		default	:
                    			break;
                    	}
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
					WT200_OkuriMsSearchSubFm.RenewFg = false;
					boolean OnFg = false;
					int row_count = tb01.getRowCount();
					Boolean setBL=Boolean.valueOf(false);
					for(int i=0;i<row_count;i++){
						if(i!=e.getFirstRow()){
							MainFmTableModel.setValueAt(setBL, i, 0);
						}else {
	
						}
					}
					String TgtClCd = A00000_Main.ClCd;
					ArrayList<String> TgtOkuriNo = new ArrayList<String>();
					for(int i=0;i<row_count;i++){
						if((boolean)MainFmTableModel.getValueAt(i, 0)) {
							TgtClCd = ""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColClCd);
							TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
							OnFg = true;
						}
					}
					Object[][] OkuriMsRt = OkuriMsRt(TgtClCd,TgtOkuriNo);
					
					int RowCount = ((DefaultTableModel)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtDefaultTableModel]).getRowCount();
					for(int i=0;i<RowCount;i++) {
						((DefaultTableModel)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtDefaultTableModel]).removeRow(0);
					}
					for(int i=0;i<((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0].length;i++) {
						if(((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i] instanceof JTextField) {
							((JTextField)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setText((String)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[3][i]);
						}
						if(((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i] instanceof JFormattedTextField) {
							((JFormattedTextField)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setText((String)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[3][i]);
						}
						if(((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i] instanceof JComboBox) {
							((JComboBox)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setSelectedIndex((int)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[3][i]);
						}
					}
					NumberFormat ni = NumberFormat.getNumberInstance();
					for(int i01=0;i01<OkuriMsRt.length;i01++) {
						Object[] SetOb = new Object[OkuriMsRt[i01].length+1];
						if(0==i01) {
							SetOb[0] = true;
							
							for(int i=0;i<((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0].length;i++) {
								String WST = B100_TextControl.Trim(""+OkuriMsRt[0][i]);
								
								if(((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i] instanceof JTextField) {
									((JTextField)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setText(WST);
								}
								if(((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i] instanceof JFormattedTextField) {
									if(null!=((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[2][i]) {
										switch((String)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[2][i]) {
											case "YYYY/MM/DD":
												WST = B100_TextControl.TextToDate(WST);
												break;
											case "#,###":
												WST = ""+ni.format(B100_TextControl.TextToInt(WST));
												break;
											case "#,###.##":
												WST = ""+ni.format(B100_TextControl.TextToFloat(WST));
												break;
											default:
												break;
										}
									}
									((JFormattedTextField)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setText(WST);
									
								}
								if(((Object[][])OkuriMsSearchSubFm[4])[0][i] instanceof JComboBox) {
									((JComboBox)((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[0][i]).setSelectedIndex(B100_ArrayListControl.ArryListGetRow((String[])((Object[][])OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtControlTgt])[2][i],WST,true));
								}
							}
						}else {
							SetOb[0] = false;
						}
						
						for(int i02=0;i02<OkuriMsRt[i01].length;i02++) {
							SetOb[1+i02] = "" + OkuriMsRt[i01][i02];
						}
						
						((DefaultTableModel)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtDefaultTableModel]).addRow(SetOb);
					}
					if(OnFg) {
						if(MsViewMode) {
							((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
							((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(true);
						}else {
							((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
						}
					}else {
						((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
					}
					WT200_OkuriMsSearchSubFm.RenewFg = true;
					RenewFg = true;
				}
			}
		});
		
		//CSVボタン押下時の挙動
		CsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutCsv("出力先選択","出荷指示（ヘッダ）検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		
		//明細付CSVボタン押下時の挙動
		MsCsvBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String Selected = B100_FolderSelect.FolderSelect("出力先選択");
					if(null!=Selected) {
						int row_count = tb01.getRowCount();
						String TgtClCd = A00000_Main.ClCd;
						ArrayList<String> TgtOkuriNo = new ArrayList<String>();
						for(int i=0;i<row_count;i++){
							TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
						}
						Object[][] OkuriMsRt = OkuriMsRt(TgtClCd,TgtOkuriNo);
						Object[][] RtOkuriMsRt = T100_OkuriMsRt.RtOkuriMsRt();
						String[][] OutData = new String[1+OkuriMsRt.length][RtOkuriHdRt.length];
						
						for(int i01=0;i01<RtOkuriHdRt.length;i01++) {
							OutData[0][i01] = (String)RtOkuriMsRt[i01][3];
						}
						for(int i=0;i<OkuriMsRt.length;i++) {
							for(int i01=0;i01<RtOkuriHdRt.length;i01++) {
								OutData[1+i][i01] = ""+OkuriMsRt[i][i01];
							}
						}
						
						String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
						String fp = Selected+"\\"+"送り状（明細）検索結果"+NowDTM+".csv";
						
						B100_TextExport.create_csv(OutData,fp,"UTF-8");
						
						//ファイル開く
						File file = new File(fp);
						Desktop desktop = Desktop.getDesktop();
						try {
							desktop.open(file);
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						
					}
					RenewFg = true;
				}
			}
		});
		
		
		//エクセル出力ボタン押下時の挙動
		ExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					B100_TableControl.TableOutPutExcel("出力先選択","出荷指示（ヘッダ）検索結果",tb01);
					RenewFg = true;
				}
			}
		});
		//明細付Excel出力ボタン押下時の挙動
		MsExcelBtn.addActionListener(new AbstractAction(){
			public void actionPerformed(ActionEvent e){
				if(RenewFg) {
					RenewFg = false;
					String Selected = B100_FolderSelect.FolderSelect("出力先選択");
					if(null!=Selected) {
						int row_count = tb01.getRowCount();
						String TgtClCd = A00000_Main.ClCd;
						ArrayList<String> TgtOkuriNo = new ArrayList<String>();
						for(int i=0;i<row_count;i++){
							TgtOkuriNo.add(""+MainFmTableModel.getValueAt(i, 1+T100_OkuriHdRt.ColOkuriNo));
						}
						Object[][] OkuriMsRt = OkuriMsRt(TgtClCd,TgtOkuriNo);
						Object[][] RtOkuriMsRt = T100_OkuriMsRt.RtOkuriMsRt();
						String[][] OutData = new String[1+OkuriMsRt.length][RtOkuriHdRt.length];
						
						for(int i01=0;i01<RtOkuriHdRt.length;i01++) {
							OutData[0][i01] = (String)RtOkuriMsRt[i01][3];
						}
						for(int i=0;i<OkuriMsRt.length;i++) {
							for(int i01=0;i01<RtOkuriHdRt.length;i01++) {
								OutData[1+i][i01] = ""+OkuriMsRt[i][i01];
							}
						}
						
						String NowDTM=B100_DateTimeControl.dtmString2(B100_DateTimeControl.dtm()[1])[1].replace(" ", "").replace("/", "").replace(":", "");
						String fp = Selected+"\\"+"送り状（明細）検索結果"+NowDTM+".xlsx";
						
						int MFG = 0;
						int OPFG = 1;
						B100_ExcelControl.EXCELL_DATA_SET(fp,"送り状（明細）検索結果",OutData ,MFG,OPFG);
						
						//ファイル開く
						File file = new File(fp);
						Desktop desktop = Desktop.getDesktop();
						try {
							desktop.open(file);
						} catch (IOException e1) {
							e1.printStackTrace();
						}
						
					}
					RenewFg = true;
				}
			}
		});
		//一括新規ボタン押下時の挙動
		SomeCreateBtn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
            	((JFrame)OkuriMsSearchSubFm[0]).setVisible(false);
            	((JFrame)OkuriMsSearchSubFm[0]).dispose();
            	
                SetX=main_fm.getX();
                SetY=main_fm.getY();
                main_fm.setVisible(false);
                main_fm.dispose();
                WT100_OkuriData_04_SomeEntry.OkuriDataSomeEntry(0,0);
            }
        });

        //EXITボタン押下時の挙動
        exit_btn.addActionListener(new AbstractAction(){
            public void actionPerformed(ActionEvent e){
            	((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).setVisible(false);
            	((JFrame)OkuriMsSearchSubFm[WT200_OkuriMsSearchSubFm.RtJFrame]).dispose();
            	
                SetX=main_fm.getX();
                SetY=main_fm.getY();
                main_fm.setVisible(false);
                main_fm.dispose();
                A00001_WorkMain.WorkMain(0,0);
            }
        });
    }
    
    private static void SearchKick(Object[][] SearchObject,DefaultTableModel MainFmTableModel,JTable tb01) {
    	int RowCount = MainFmTableModel.getRowCount();
    	for(int i=0;i<RowCount;i++) {
    		MainFmTableModel.removeRow(0);
    	}
    	String[] GetString = new String[SearchObject.length];
    	for(int i=0;i<SearchObject.length;i++) {
        	switch((String)SearchObject[i][1]) {
        		case "JComboBox":
        			GetString[i]	= ((String[])SearchObject[i][2])[((JComboBox)SearchObject[i][0]).getSelectedIndex()];
        			break;
        		case "JTextField":
        			GetString[i]	= ((JTextField)SearchObject[i][0]).getText();
        			break;
        		case "JFormattedTextField":
        			GetString[i]	= ((JFormattedTextField)SearchObject[i][0]).getText();
        			break;
        		default	:
        			GetString[i]	= "";
        			break;
        	}
        }
    	
    	
    	String GetSearchInvoiceWHCD			= GetString[ColSearchInvoiceWHCD];
        String GetSearchClGpCD				= GetString[ColSearchClGpCD];
        String GetSearchClCd				= GetString[ColSearchClCd];
        String GetSearchOkuriNo				= GetString[ColSearchOkuriNo];
        String GetSearchClDeliNo			= GetString[ColSearchClDeliNo];
        String GetSearchPickupWhCd			= GetString[ColSearchPickupWhCd];
        String GetSearchPurposeFG			= GetString[ColSearchPurposeFG];
        String GetSearchPlanDateStr			= GetString[ColSearchPlanDateStr];
        String GetSearchPlanDateEnd			= GetString[ColSearchPlanDateEnd];
        String GetSearchShipDateStr			= GetString[ColSearchShipDateStr];
        String GetSearchShipDateEnd			= GetString[ColSearchShipDateEnd];
        String GetSearchSPPlanDateStr		= GetString[ColSearchSPPlanDateStr];
        String GetSearchSPPlanDateEnd		= GetString[ColSearchSPPlanDateEnd];
        String GetSearchSPDateStr			= GetString[ColSearchSPDateStr];
        String GetSearchSPDateEnd			= GetString[ColSearchSPDateEnd];
        String GetSearchWmsShipDateStr		= GetString[ColSearchWmsShipDateStr];
		String GetSearchWmsShipDateEnd		= GetString[ColSearchWmsShipDateEnd];

        String GetSearchDeliCd				= GetString[ColSearchDeliCd];
        String GetSearchClDeliCd			= GetString[ColSearchClDeliCd];
        String GetSearchDeliName			= GetString[ColSearchDeliName];
        String GetSearchDeliPost			= GetString[ColSearchDeliPost];
        String GetSearchDeliAdd				= GetString[ColSearchDeliAdd];
        String GetSearchDeliTel				= GetString[ColSearchDeliTel];
        String GetSearchNiokuriCd			= GetString[ColSearchNiokuriCd];
        String GetSearchNiokuriName			= GetString[ColSearchNiokuriName];
        String GetSearchStatus				= GetString[ColSearchStatus];
        String GetSearchWmsStatus			= GetString[ColSearchWmsStatus];
        String GetSearchCom					= GetString[ColSearchCom];

        String GetSearchDeliveryTypeCd01 	= GetString[ColSearchDeliveryTypeCd01];
        String GetSearchCodFG        		= GetString[ColSearchCodFG];
        String GetSearchCodPayTotalMin		= GetString[ColSearchCodPayTotalMin];
        String GetSearchCodPayTotalMax		= GetString[ColSearchCodPayTotalMax];
        String GetSearchTotalQtyMin			= GetString[ColSearchTotalQtyMin];
        String GetSearchTotalQtyMax			= GetString[ColSearchTotalQtyMax];
        String GetSearchTotalWeightMin		= GetString[ColSearchTotalWeightMin];
        String GetSearchTotalWeightMax		= GetString[ColSearchTotalWeightMax];
        String GetSearchTotalSizeMin		= GetString[ColSearchTotalSizeMin];
        String GetSearchTotalSizeMax		= GetString[ColSearchTotalSizeMax];
        String GetSearchMsItemCd			= GetString[ColSearchMsItemCd];
        String GetSearchClItemCd			= GetString[ColSearchClItemCd];
        String GetSearchMsItemName			= GetString[ColSearchMsItemName];
        String GetSearchMsLot				= GetString[ColSearchMsLot];
        String GetSearchMsExpDateStr		= GetString[ColSearchMsExpDateStr];
        String GetSearchMsExpDateEnd		= GetString[ColSearchMsExpDateEnd];
    	
        Object[][] OkuriHdRt = OkuriHdRt(
        		GetSearchInvoiceWHCD, GetSearchClGpCD, GetSearchClCd,
                GetSearchOkuriNo, GetSearchClDeliNo, GetSearchPickupWhCd, GetSearchPurposeFG,
                GetSearchPlanDateStr, GetSearchShipDateStr, GetSearchSPPlanDateStr, GetSearchSPDateStr,
                GetSearchPlanDateEnd, GetSearchShipDateEnd, GetSearchSPPlanDateEnd, GetSearchSPDateEnd,
                GetSearchWmsShipDateStr,GetSearchWmsShipDateEnd,
                GetSearchTotalWeightMin, GetSearchTotalSizeMin, GetSearchTotalQtyMin,
                GetSearchTotalWeightMax, GetSearchTotalSizeMax, GetSearchTotalQtyMax,
                GetSearchDeliveryTypeCd01, GetSearchCodFG, GetSearchCodPayTotalMin, GetSearchCodPayTotalMax,
                GetSearchNiokuriCd, GetSearchNiokuriName,
                GetSearchDeliCd, GetSearchClDeliCd, GetSearchDeliName, GetSearchDeliPost, GetSearchDeliAdd, GetSearchDeliTel,
                GetSearchCom, GetSearchStatus, GetSearchWmsStatus,
                GetSearchMsItemCd, GetSearchMsItemName, GetSearchClItemCd, GetSearchMsLot,
                GetSearchMsExpDateStr, GetSearchMsExpDateEnd);

        if(0==OkuriHdRt.length) {
            B100_TableControl.AddSortOFF(tb01,MainFmTableModel);
        }else {
            for(int i=0;i<OkuriHdRt.length;i++) {
                Object[] SetOb = new Object[OkuriHdRt[i].length+1];
                SetOb[0] = false;
                for(int i01=0;i01<OkuriHdRt[i].length;i01++) {
                    SetOb[i01+1] = ""+OkuriHdRt[i][i01];
                }
                MainFmTableModel.addRow(SetOb);
            }
            B100_TableControl.AddSortON(tb01,MainFmTableModel);
        }
    }

	private static Object[][] OkuriMsRt(String TgtClCd,ArrayList<String> TgtOkuriNo){
		if("".equals(TgtClCd)) {TgtClCd=A00000_Main.ClCd;}
		
		ArrayList<String> SearchInvoiceWHCD			= new ArrayList<String>();	//倉庫CD
		ArrayList<String> SearchClGpCD				= new ArrayList<String>();	//荷主グループCD
		ArrayList<String> SearchClCd				= new ArrayList<String>();	//荷主CD
		ArrayList<String> SearchOkuriNo				= TgtOkuriNo;	//送り状番号
		ArrayList<String> SearchClDeliNo			= new ArrayList<String>();	//荷主管理番号
		ArrayList<String> SearchPickupWhCd			= new ArrayList<String>();	//集荷倉庫CD
		ArrayList<String> SearchPurposeFG			= new ArrayList<String>();	//目的フラグ
		ArrayList<String> SearchPlanDateStr			= new ArrayList<String>();	//出荷予定日開始
		ArrayList<String> SearchShipDateStr			= new ArrayList<String>();	//出荷実績日開始
		ArrayList<String> SearchSPPlanDateStr		= new ArrayList<String>();	//着日指定開始
		ArrayList<String> SearchSPDateStr			= new ArrayList<String>();	//着日実績開始
		
		ArrayList<String> SearchPlanDateEnd			= new ArrayList<String>();	//出荷予定日終了
		ArrayList<String> SearchShipDateEnd			= new ArrayList<String>();	//出荷実績日終了
		ArrayList<String> SearchSPPlanDateEnd		= new ArrayList<String>();	//着日指定終了
		ArrayList<String> SearchSPDateEnd			= new ArrayList<String>();	//着日実績終了
		
		ArrayList<Float> SearchTotalWeightMin		= new ArrayList<Float>();	//荷物重量(kg)最小
		ArrayList<Float> SearchTotalSizeMin			= new ArrayList<Float>();	//荷物サイズ最小
		ArrayList<Integer> SearchTotalQtyMin		= new ArrayList<Integer>();	//個口数最小
		
		ArrayList<Float> SearchTotalWeightMax		= new ArrayList<Float>();	//荷物重量(kg)最大
		ArrayList<Float> SearchTotalSizeMax			= new ArrayList<Float>();	//荷物サイズ最大
		ArrayList<Integer> SearchTotalQtyMax		= new ArrayList<Integer>();	//個口数最大
		
		ArrayList<String> SearchDeliveryTypeCd01	= new ArrayList<String>();	//運送タイプ01
		ArrayList<String> SearchDeliveryTypeCd02	= new ArrayList<String>();	//運送タイプ02
		ArrayList<String> SearchDeliveryTypeCd03	= new ArrayList<String>();	//運送タイプ03
		ArrayList<String> SearchDeliveryTypeCd04	= new ArrayList<String>();	//運送タイプ04
		ArrayList<String> SearchDeliveryTypeCd05	= new ArrayList<String>();	//運送タイプ05
		
		ArrayList<Integer> SearchCodFG				= new ArrayList<Integer>();	//代引区分
		ArrayList<Integer> SearchCodPayTotalMin		= new ArrayList<Integer>();	//代引収受金額合計最小
		ArrayList<Integer> SearchCodPayTotalMax		= new ArrayList<Integer>();	//代引収受金額合計最大
		
		ArrayList<Integer> SearchChildrenFG			= new ArrayList<Integer>();	//子伝票区分
		ArrayList<String> SearchParentOkuriNo		= new ArrayList<String>();	//親伝票番号
		
		ArrayList<String> SearchNiokuriCd			= new ArrayList<String>();	//荷送人CD
		ArrayList<String> SearchNiokuriDepartmentCd	= new ArrayList<String>();	//荷送人部署CD
		ArrayList<String> SearchNiokuriName			= new ArrayList<String>();	//荷送人名称
		ArrayList<String> SearchNiokuriPost			= new ArrayList<String>();	//荷送人郵便番号
		ArrayList<String> SearchNiokuriAdd			= new ArrayList<String>();	//荷送人住所
		ArrayList<String> SearchNioKuriTel			= new ArrayList<String>();	//荷送人Tel
		ArrayList<String> SearchNioKuriFax			= new ArrayList<String>();	//荷送人Fax
		ArrayList<String> SearchNioKuriMail			= new ArrayList<String>();	//荷送人Mail
		ArrayList<String> SearchNiokuriMunicCd		= new ArrayList<String>();	//荷送人市区町村CD
		
		ArrayList<String> SearchDeliCd				= new ArrayList<String>();	//届先CD
		ArrayList<String> SearchClDeliCd			= new ArrayList<String>();	//荷主届先CD
		ArrayList<String> SearchDeliDepartmentCd	= new ArrayList<String>();	//届先部署CD
		ArrayList<String> SearchDeliName			= new ArrayList<String>();	//届先名称
		ArrayList<String> SearchDeliPost			= new ArrayList<String>();	//届先郵便番号
		ArrayList<String> SearchDeliAdd				= new ArrayList<String>();	//届先住所
		ArrayList<String> SearchDeliTel				= new ArrayList<String>();	//届先Tel
		ArrayList<String> SearchDeliFax				= new ArrayList<String>();	//届先Fax
		ArrayList<String> SearchDeliMail			= new ArrayList<String>();	//届先Mail
		ArrayList<String> SearchDeliMunicCd			= new ArrayList<String>();	//届先市区町村CD
		
		ArrayList<String> SearchCom					= new ArrayList<String>();	//コメント
		ArrayList<Integer> SearchStatus				= new ArrayList<Integer>();	//運送ステータス
		
		ArrayList<Integer> SearchFeeFixFG			= new ArrayList<Integer>();	//運賃確定フラグ
		ArrayList<Integer> SearchReceiptStampFG		= new ArrayList<Integer>();	//受領印フラグ
		ArrayList<Integer> SearchInvoiceStatus		= new ArrayList<Integer>();	//請求ステータス
		
		ArrayList<Integer> SearchWithOutTaxTotalMin	= new ArrayList<Integer>();	//税別運賃合計最小
		ArrayList<Integer> SearchTotalFeeMin		= new ArrayList<Integer>();	//税込運賃合計税込運賃合計
		ArrayList<String> SearchFeeFixDateStr		= new ArrayList<String>();	//運賃確定日時開始
		ArrayList<String> SearchReceiptStampDateStr	= new ArrayList<String>();	//受領印日時開始
		ArrayList<String> SearchEntryDateStr		= new ArrayList<String>();	//登録日終了
		ArrayList<String> SearchUpdateDateStr		= new ArrayList<String>();	//更新日終了
		
		ArrayList<Integer> SearchWithOutTaxTotalMax	= new ArrayList<Integer>();	//税別運賃合計最大
		ArrayList<Integer> SearchTotalFeeMax		= new ArrayList<Integer>();	//税込運賃合計最大
		ArrayList<String> SearchFeeFixDateEnd		= new ArrayList<String>();	//運賃確定日時終了
		ArrayList<String> SearchReceiptStampDateEnd	= new ArrayList<String>();	//受領印日時終了
		ArrayList<String> SearchEntryDateEnd		= new ArrayList<String>();	//登録日終了
		ArrayList<String> SearchUpdateDateEnd		= new ArrayList<String>();	//更新日終了
		
		ArrayList<String> SearchEntryUser			= new ArrayList<String>();	//登録者
		ArrayList<String> SearchUpdateUser			= new ArrayList<String>();	//更新者
		ArrayList<String> SearchEntryPG				= new ArrayList<String>();	//登録プログラム
		ArrayList<String> SearchUpdatePG			= new ArrayList<String>();	//更新プログラム
		ArrayList<String> SearchUseFeeBasePtCd		= new ArrayList<String>();	//運転計算タリフ
		ArrayList<Integer> SearchWmsStatus			= new ArrayList<Integer>();	//倉庫出荷ステータス
		ArrayList<String> SearchWmsShipDateStr		= new ArrayList<String>();	//倉庫出荷日時開始
		ArrayList<String> SearchWmsShipDateEnd		= new ArrayList<String>();	//倉庫出荷日時終了
		ArrayList<String> SearchCourseGpCd			= new ArrayList<String>();	//配車コースグループコード
		ArrayList<String> SearchCourseCD			= new ArrayList<String>();	//配車コースコード
		ArrayList<Integer> SearchCourseCDEda		= new ArrayList<Integer>();	//配車コースコード枝番
		ArrayList<String> SearchPitGrp				= new ArrayList<String>();	//荷物払出ピットグループ
		ArrayList<String> SearchPit					= new ArrayList<String>();	//荷物払出ピット
		
		ArrayList<String> SearchMsItemCd			= new ArrayList<String>();	//商品CD
		ArrayList<String> SearchMsItemName			= new ArrayList<String>();	//商品名
		
		ArrayList<String> SearchClItemCd			= new ArrayList<String>();	//荷主商品CD
		
		ArrayList<String> SearchMsCategoryCd		= new ArrayList<String>();	//カテゴリCD
		ArrayList<String> SearchMsCategoryName		= new ArrayList<String>();	//カテゴリ名
		ArrayList<String> SearchMsTildFG			= new ArrayList<String>();	//温度区分
		ArrayList<String> SearchMsTildName			= new ArrayList<String>();	//温度区分名
		
		ArrayList<String> SearchMsLot				= new ArrayList<String>();	//ロット指定
		ArrayList<String> SearchMsExpDateStr		= new ArrayList<String>();	//賞味期限指定開始
		ArrayList<String> SearchMsExpDateEnd		= new ArrayList<String>();	//賞味期限指定終了
		ArrayList<Integer> SearchMsPackingType		= new ArrayList<Integer>();	//荷姿タイプ
		
		boolean AllSearch = false;
		if(null!=TgtOkuriNo && 0<TgtOkuriNo.size()) {
			SearchClCd.add(TgtClCd);
		}
		
		Object[][] OkuriMsRt	= T100_OkuriMsRt.OkuriMsRt(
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
		return OkuriMsRt;
	}
    
    /**************************************************************************
     * 画面検索条件をT100_OkuriHdRt用ArrayListへ変換して検索
     * 画面未採用条件は空配列で渡す。
     **************************************************************************/
    private static Object[][] OkuriHdRt(
            String GetSearchInvoiceWHCD, String GetSearchClGpCD, String GetSearchClCd,
            String GetSearchOkuriNo, String GetSearchClDeliNo, String GetSearchPickupWhCd, String GetSearchPurposeFG,
            String GetSearchPlanDateStr, String GetSearchShipDateStr, String GetSearchSPPlanDateStr, String GetSearchSPDateStr,
            String GetSearchPlanDateEnd, String GetSearchShipDateEnd, String GetSearchSPPlanDateEnd, String GetSearchSPDateEnd,
            String GetSearchWmsShipDateStr,String GetSearchWmsShipDateEnd,
            String GetSearchTotalWeightMin, String GetSearchTotalSizeMin, String GetSearchTotalQtyMin,
            String GetSearchTotalWeightMax, String GetSearchTotalSizeMax, String GetSearchTotalQtyMax,
            String GetSearchDeliveryTypeCd01, String GetSearchCodFG, String GetSearchCodPayTotalMin, String GetSearchCodPayTotalMax,
            String GetSearchNiokuriCd, String GetSearchNiokuriName,
            String GetSearchDeliCd, String GetSearchClDeliCd, String GetSearchDeliName, String GetSearchDeliPost, String GetSearchDeliAdd, String GetSearchDeliTel,
            String GetSearchCom, String GetSearchStatus, String GetSearchWmsStatus,
            String GetSearchMsItemCd, String GetSearchMsItemName, String GetSearchClItemCd, String GetSearchMsLot,
            String GetSearchMsExpDateStr, String GetSearchMsExpDateEnd) {

        GetSearchInvoiceWHCD = B100_TextControl.Trim(GetSearchInvoiceWHCD);
        GetSearchClGpCD = B100_TextControl.Trim(GetSearchClGpCD);
        GetSearchClCd = B100_TextControl.Trim(GetSearchClCd);
        GetSearchOkuriNo = B100_TextControl.Trim(GetSearchOkuriNo);
        GetSearchClDeliNo = B100_TextControl.Trim(GetSearchClDeliNo);
        GetSearchPickupWhCd = B100_TextControl.Trim(GetSearchPickupWhCd);
        GetSearchPurposeFG = B100_TextControl.Trim(GetSearchPurposeFG);
        
        GetSearchPlanDateStr = B100_TextControl.TextToDate(GetSearchPlanDateStr);
        GetSearchShipDateStr = B100_TextControl.TextToDate(GetSearchShipDateStr);
        GetSearchSPPlanDateStr = B100_TextControl.TextToDate(GetSearchSPPlanDateStr);
        GetSearchSPDateStr = B100_TextControl.TextToDate(GetSearchSPDateStr);
        GetSearchPlanDateEnd = B100_TextControl.TextToDate(GetSearchPlanDateEnd);
        GetSearchShipDateEnd = B100_TextControl.TextToDate(GetSearchShipDateEnd);
        GetSearchSPPlanDateEnd = B100_TextControl.TextToDate(GetSearchSPPlanDateEnd);
        GetSearchSPDateEnd = B100_TextControl.TextToDate(GetSearchSPDateEnd);
        GetSearchWmsShipDateStr = B100_TextControl.TextToDate(GetSearchWmsShipDateStr);
        GetSearchWmsShipDateEnd = B100_TextControl.TextToDate(GetSearchWmsShipDateEnd);
        
        GetSearchTotalWeightMin = B100_TextControl.Trim(GetSearchTotalWeightMin);
        GetSearchTotalSizeMin = B100_TextControl.Trim(GetSearchTotalSizeMin);
        GetSearchTotalQtyMin = B100_TextControl.Trim(GetSearchTotalQtyMin);
        GetSearchTotalWeightMax = B100_TextControl.Trim(GetSearchTotalWeightMax);
        GetSearchTotalSizeMax = B100_TextControl.Trim(GetSearchTotalSizeMax);
        GetSearchTotalQtyMax = B100_TextControl.Trim(GetSearchTotalQtyMax);
        GetSearchDeliveryTypeCd01 = B100_TextControl.Trim(GetSearchDeliveryTypeCd01);
        GetSearchCodFG = B100_TextControl.Trim(GetSearchCodFG);
        GetSearchCodPayTotalMin = B100_TextControl.Trim(GetSearchCodPayTotalMin);
        GetSearchCodPayTotalMax = B100_TextControl.Trim(GetSearchCodPayTotalMax);
        GetSearchNiokuriCd = B100_TextControl.Trim(GetSearchNiokuriCd);
        GetSearchNiokuriName = B100_TextControl.Trim(GetSearchNiokuriName);
        GetSearchDeliCd = B100_TextControl.Trim(GetSearchDeliCd);
        GetSearchClDeliCd = B100_TextControl.Trim(GetSearchClDeliCd);
        GetSearchDeliName = B100_TextControl.Trim(GetSearchDeliName);
        GetSearchDeliPost = B100_TextControl.Trim(GetSearchDeliPost);
        GetSearchDeliAdd = B100_TextControl.Trim(GetSearchDeliAdd);
        GetSearchDeliTel = B100_TextControl.Trim(GetSearchDeliTel);
        GetSearchCom = B100_TextControl.Trim(GetSearchCom);
        GetSearchStatus = B100_TextControl.Trim(GetSearchStatus);
        GetSearchWmsStatus = B100_TextControl.Trim(GetSearchWmsStatus);
        GetSearchMsItemCd = B100_TextControl.Trim(GetSearchMsItemCd);
        GetSearchMsItemName = B100_TextControl.Trim(GetSearchMsItemName);
        GetSearchClItemCd = B100_TextControl.Trim(GetSearchClItemCd);
        GetSearchMsLot = B100_TextControl.Trim(GetSearchMsLot);
        GetSearchMsExpDateStr = B100_TextControl.TextToDate(GetSearchMsExpDateStr);
        GetSearchMsExpDateEnd = B100_TextControl.TextToDate(GetSearchMsExpDateEnd);

        if(!"".equals(GetSearchTotalWeightMin)){GetSearchTotalWeightMin=B100_TextControl.num_only_String02(GetSearchTotalWeightMin);}
        if(!"".equals(GetSearchTotalWeightMax)){GetSearchTotalWeightMax=B100_TextControl.num_only_String02(GetSearchTotalWeightMax);}
        if(!"".equals(GetSearchTotalSizeMin)){GetSearchTotalSizeMin=B100_TextControl.num_only_String02(GetSearchTotalSizeMin);}
        if(!"".equals(GetSearchTotalSizeMax)){GetSearchTotalSizeMax=B100_TextControl.num_only_String02(GetSearchTotalSizeMax);}
        if(!"".equals(GetSearchTotalQtyMin)){GetSearchTotalQtyMin=B100_TextControl.num_only_String02(GetSearchTotalQtyMin);}
        if(!"".equals(GetSearchTotalQtyMax)){GetSearchTotalQtyMax=B100_TextControl.num_only_String02(GetSearchTotalQtyMax);}
        if(!"".equals(GetSearchCodFG)){GetSearchCodFG=B100_TextControl.num_only_String02(GetSearchCodFG);}
        if(!"".equals(GetSearchCodPayTotalMin)){GetSearchCodPayTotalMin=B100_TextControl.num_only_String02(GetSearchCodPayTotalMin);}
        if(!"".equals(GetSearchCodPayTotalMax)){GetSearchCodPayTotalMax=B100_TextControl.num_only_String02(GetSearchCodPayTotalMax);}
        if(!"".equals(GetSearchStatus)){GetSearchStatus=B100_TextControl.num_only_String02(GetSearchStatus);}
        if(!"".equals(GetSearchWmsStatus)){GetSearchWmsStatus=B100_TextControl.num_only_String02(GetSearchWmsStatus);}

        ArrayList<String> SearchInvoiceWHCD = new ArrayList<String>();
        ArrayList<String> SearchClGpCD = new ArrayList<String>();
        ArrayList<String> SearchClCd = new ArrayList<String>();
        ArrayList<String> SearchOkuriNo = new ArrayList<String>();
        ArrayList<String> SearchClDeliNo = new ArrayList<String>();
        ArrayList<String> SearchPickupWhCd = new ArrayList<String>();
        ArrayList<String> SearchPurposeFG = new ArrayList<String>();
        ArrayList<String> SearchPlanDateStr = new ArrayList<String>();
        ArrayList<String> SearchShipDateStr = new ArrayList<String>();
        ArrayList<String> SearchSPPlanDateStr = new ArrayList<String>();
        ArrayList<String> SearchSPDateStr = new ArrayList<String>();
        ArrayList<String> SearchPlanDateEnd = new ArrayList<String>();
        ArrayList<String> SearchShipDateEnd = new ArrayList<String>();
        ArrayList<String> SearchSPPlanDateEnd = new ArrayList<String>();
        ArrayList<String> SearchSPDateEnd = new ArrayList<String>();
        ArrayList<Float> SearchTotalWeightMin = new ArrayList<Float>();
        ArrayList<Float> SearchTotalSizeMin = new ArrayList<Float>();
        ArrayList<Integer> SearchTotalQtyMin = new ArrayList<Integer>();
        ArrayList<Float> SearchTotalWeightMax = new ArrayList<Float>();
        ArrayList<Float> SearchTotalSizeMax = new ArrayList<Float>();
        ArrayList<Integer> SearchTotalQtyMax = new ArrayList<Integer>();
        ArrayList<String> SearchDeliveryTypeCd = new ArrayList<String>();
        ArrayList<String> SearchDeliveryTypeCd02 = new ArrayList<String>();
        ArrayList<String> SearchDeliveryTypeCd03 = new ArrayList<String>();
        ArrayList<String> SearchDeliveryTypeCd04 = new ArrayList<String>();
        ArrayList<String> SearchDeliveryTypeCd05 = new ArrayList<String>();
        ArrayList<Integer> SearchCodFG = new ArrayList<Integer>();
        ArrayList<Integer> SearchCodPayTotalMin = new ArrayList<Integer>();
        ArrayList<Integer> SearchCodPayTotalMax = new ArrayList<Integer>();
        ArrayList<Integer> SearchChildrenFG = new ArrayList<Integer>();
        ArrayList<String> SearchParentOkuriNo = new ArrayList<String>();
        ArrayList<String> SearchNiokuriCd = new ArrayList<String>();
        ArrayList<String> SearchNiokuriDepartmentCd = new ArrayList<String>();
        ArrayList<String> SearchNiokuriName = new ArrayList<String>();
        ArrayList<String> SearchNiokuriPost = new ArrayList<String>();
        ArrayList<String> SearchNiokuriAdd = new ArrayList<String>();
        ArrayList<String> SearchNioKuriTel = new ArrayList<String>();
        ArrayList<String> SearchNioKuriFax = new ArrayList<String>();
        ArrayList<String> SearchNioKuriMail = new ArrayList<String>();
        ArrayList<String> SearchNiokuriMunicCd = new ArrayList<String>();
        ArrayList<String> SearchDeliCd = new ArrayList<String>();
        ArrayList<String> SearchClDeliCd = new ArrayList<String>();
        ArrayList<String> SearchDeliDepartmentCd = new ArrayList<String>();
        ArrayList<String> SearchDeliName = new ArrayList<String>();
        ArrayList<String> SearchDeliPost = new ArrayList<String>();
        ArrayList<String> SearchDeliAdd = new ArrayList<String>();
        ArrayList<String> SearchDeliTel = new ArrayList<String>();
        ArrayList<String> SearchDeliFax = new ArrayList<String>();
        ArrayList<String> SearchDeliMail = new ArrayList<String>();
        ArrayList<String> SearchDeliMunicCd = new ArrayList<String>();
        ArrayList<String> SearchCom = new ArrayList<String>();
        ArrayList<Integer> SearchStatus = new ArrayList<Integer>();
        ArrayList<Integer> SearchFeeFixFG = new ArrayList<Integer>();
        ArrayList<Integer> SearchReceiptStampFG = new ArrayList<Integer>();
        ArrayList<Integer> SearchInvoiceStatus = new ArrayList<Integer>();
        ArrayList<Integer> SearchWithOutTaxTotalMin = new ArrayList<Integer>();
        ArrayList<Integer> SearchTotalFeeMin = new ArrayList<Integer>();
        ArrayList<String> SearchFeeFixDateStr = new ArrayList<String>();
        ArrayList<String> SearchReceiptStampDateStr = new ArrayList<String>();
        ArrayList<String> SearchEntryDateStr = new ArrayList<String>();
        ArrayList<String> SearchUpdateDateStr = new ArrayList<String>();
        ArrayList<Integer> SearchWithOutTaxTotalMax = new ArrayList<Integer>();
        ArrayList<Integer> SearchTotalFeeMax = new ArrayList<Integer>();
        ArrayList<String> SearchFeeFixDateEnd = new ArrayList<String>();
        ArrayList<String> SearchReceiptStampDateEnd = new ArrayList<String>();
        ArrayList<String> SearchEntryDateEnd = new ArrayList<String>();
        ArrayList<String> SearchUpdateDateEnd = new ArrayList<String>();
        ArrayList<String> SearchEntryUser = new ArrayList<String>();
        ArrayList<String> SearchUpdateUser = new ArrayList<String>();
        ArrayList<String> SearchEntryPG = new ArrayList<String>();
        ArrayList<String> SearchUpdatePG = new ArrayList<String>();
        ArrayList<String> SearchUseFeeBasePtCd = new ArrayList<String>();
        ArrayList<Integer> SearchWmsStatus = new ArrayList<Integer>();
        ArrayList<String> SearchWmsShipDateStr = new ArrayList<String>();
        ArrayList<String> SearchWmsShipDateEnd = new ArrayList<String>();
        ArrayList<String> SearchCourseGpCd = new ArrayList<String>();
        ArrayList<String> SearchCourseCD = new ArrayList<String>();
        ArrayList<Integer> SearchCourseCDEda = new ArrayList<Integer>();
        ArrayList<String> SearchPitGrp = new ArrayList<String>();
        ArrayList<String> SearchPit = new ArrayList<String>();
        ArrayList<String> SearchMsItemCd = new ArrayList<String>();
        ArrayList<String> SearchMsItemName = new ArrayList<String>();
        ArrayList<String> SearchClItemCd = new ArrayList<String>();
        ArrayList<String> SearchMsCategoryCd = new ArrayList<String>();
        ArrayList<String> SearchMsCategoryName = new ArrayList<String>();
        ArrayList<String> SearchMsTildFG = new ArrayList<String>();
        ArrayList<String> SearchMsTildName = new ArrayList<String>();
        ArrayList<String> SearchMsLot = new ArrayList<String>();
        ArrayList<String> SearchMsExpDateStr = new ArrayList<String>();
        ArrayList<String> SearchMsExpDateEnd = new ArrayList<String>();
        ArrayList<Integer> SearchMsPackingType = new ArrayList<Integer>();

        if(!"".equals(GetSearchInvoiceWHCD)){SearchInvoiceWHCD.add(GetSearchInvoiceWHCD);}
        if(!"".equals(GetSearchClGpCD)){SearchClGpCD.add(GetSearchClGpCD);}
        if(!"".equals(GetSearchClCd)){SearchClCd.add(GetSearchClCd);}
        if(!"".equals(GetSearchOkuriNo)){SearchOkuriNo.add(GetSearchOkuriNo);}
        if(!"".equals(GetSearchClDeliNo)){SearchClDeliNo.add(GetSearchClDeliNo);}
        if(!"".equals(GetSearchPickupWhCd)){SearchPickupWhCd.add(GetSearchPickupWhCd);}
        if(!"".equals(GetSearchPurposeFG)){SearchPurposeFG.add(GetSearchPurposeFG);}
        if(!"".equals(GetSearchPlanDateStr)){SearchPlanDateStr.add(GetSearchPlanDateStr);}
        if(!"".equals(GetSearchShipDateStr)){SearchShipDateStr.add(GetSearchShipDateStr);}
        if(!"".equals(GetSearchSPPlanDateStr)){SearchSPPlanDateStr.add(GetSearchSPPlanDateStr);}
        if(!"".equals(GetSearchSPDateStr)){SearchSPDateStr.add(GetSearchSPDateStr);}
        if(!"".equals(GetSearchPlanDateEnd)){SearchPlanDateEnd.add(GetSearchPlanDateEnd);}
        if(!"".equals(GetSearchShipDateEnd)){SearchShipDateEnd.add(GetSearchShipDateEnd);}
        if(!"".equals(GetSearchSPPlanDateEnd)){SearchSPPlanDateEnd.add(GetSearchSPPlanDateEnd);}
        if(!"".equals(GetSearchSPDateEnd)){SearchSPDateEnd.add(GetSearchSPDateEnd);}
        if(!"".equals(GetSearchWmsShipDateStr)){SearchWmsShipDateStr.add(GetSearchWmsShipDateStr);}
        if(!"".equals(GetSearchWmsShipDateEnd)){SearchWmsShipDateEnd.add(GetSearchWmsShipDateEnd);}
        if(!"".equals(GetSearchTotalWeightMin)){SearchTotalWeightMin.add(Float.parseFloat(GetSearchTotalWeightMin));}
        if(!"".equals(GetSearchTotalSizeMin)){SearchTotalSizeMin.add(Float.parseFloat(GetSearchTotalSizeMin));}
        if(!"".equals(GetSearchTotalQtyMin)){SearchTotalQtyMin.add((int)Float.parseFloat(GetSearchTotalQtyMin));}
        if(!"".equals(GetSearchTotalWeightMax)){SearchTotalWeightMax.add(Float.parseFloat(GetSearchTotalWeightMax));}
        if(!"".equals(GetSearchTotalSizeMax)){SearchTotalSizeMax.add(Float.parseFloat(GetSearchTotalSizeMax));}
        if(!"".equals(GetSearchTotalQtyMax)){SearchTotalQtyMax.add((int)Float.parseFloat(GetSearchTotalQtyMax));}
        if(!"".equals(GetSearchDeliveryTypeCd01)){SearchDeliveryTypeCd.add(GetSearchDeliveryTypeCd01);}
        if(!"".equals(GetSearchCodFG)){SearchCodFG.add((int)Float.parseFloat(GetSearchCodFG));}
        if(!"".equals(GetSearchCodPayTotalMin)){SearchCodPayTotalMin.add((int)Float.parseFloat(GetSearchCodPayTotalMin));}
        if(!"".equals(GetSearchCodPayTotalMax)){SearchCodPayTotalMax.add((int)Float.parseFloat(GetSearchCodPayTotalMax));}
        if(!"".equals(GetSearchNiokuriCd)){SearchNiokuriCd.add(GetSearchNiokuriCd);}
        if(!"".equals(GetSearchNiokuriName)){SearchNiokuriName.add(GetSearchNiokuriName);}
        if(!"".equals(GetSearchDeliCd)){SearchDeliCd.add(GetSearchDeliCd);}
        if(!"".equals(GetSearchClDeliCd)){SearchClDeliCd.add(GetSearchClDeliCd);}
        if(!"".equals(GetSearchDeliName)){SearchDeliName.add(GetSearchDeliName);}
        if(!"".equals(GetSearchDeliPost)){SearchDeliPost.add(GetSearchDeliPost);}
        if(!"".equals(GetSearchDeliAdd)){SearchDeliAdd.add(GetSearchDeliAdd);}
        if(!"".equals(GetSearchDeliTel)){SearchDeliTel.add(GetSearchDeliTel);}
        if(!"".equals(GetSearchCom)){SearchCom.add(GetSearchCom);}
        if(!"".equals(GetSearchStatus)){SearchStatus.add((int)Float.parseFloat(GetSearchStatus));}
        if(!"".equals(GetSearchWmsStatus)){SearchWmsStatus.add((int)Float.parseFloat(GetSearchWmsStatus));}
        if(!"".equals(GetSearchMsItemCd)){SearchMsItemCd.add(GetSearchMsItemCd);}
        if(!"".equals(GetSearchMsItemName)){SearchMsItemName.add(GetSearchMsItemName);}
        if(!"".equals(GetSearchClItemCd)){SearchClItemCd.add(GetSearchClItemCd);}
        if(!"".equals(GetSearchMsLot)){SearchMsLot.add(GetSearchMsLot);}
        if(!"".equals(GetSearchMsExpDateStr)){SearchMsExpDateStr.add(GetSearchMsExpDateStr);}
        if(!"".equals(GetSearchMsExpDateEnd)){SearchMsExpDateEnd.add(GetSearchMsExpDateEnd);}
        

        boolean AllSearch = false;
        return T100_OkuriHdRt.OkuriHdRt(
                SearchInvoiceWHCD, SearchClGpCD, SearchClCd, SearchOkuriNo, SearchClDeliNo, SearchPickupWhCd, SearchPurposeFG,
                SearchPlanDateStr, SearchShipDateStr, SearchSPPlanDateStr, SearchSPDateStr,
                SearchPlanDateEnd, SearchShipDateEnd, SearchSPPlanDateEnd, SearchSPDateEnd,
                SearchTotalWeightMin, SearchTotalSizeMin, SearchTotalQtyMin,
                SearchTotalWeightMax, SearchTotalSizeMax, SearchTotalQtyMax,
                SearchDeliveryTypeCd, SearchDeliveryTypeCd02, SearchDeliveryTypeCd03, SearchDeliveryTypeCd04, SearchDeliveryTypeCd05,
                SearchCodFG, SearchCodPayTotalMin, SearchCodPayTotalMax,
                SearchChildrenFG, SearchParentOkuriNo,
                SearchNiokuriCd, SearchNiokuriDepartmentCd, SearchNiokuriName, SearchNiokuriPost, SearchNiokuriAdd, SearchNioKuriTel, SearchNioKuriFax, SearchNioKuriMail, SearchNiokuriMunicCd,
                SearchDeliCd, SearchClDeliCd, SearchDeliDepartmentCd, SearchDeliName, SearchDeliPost, SearchDeliAdd, SearchDeliTel, SearchDeliFax, SearchDeliMail, SearchDeliMunicCd,
                SearchCom, SearchStatus,
                SearchFeeFixFG, SearchReceiptStampFG, SearchInvoiceStatus,
                SearchWithOutTaxTotalMin, SearchTotalFeeMin, SearchFeeFixDateStr, SearchReceiptStampDateStr, SearchEntryDateStr, SearchUpdateDateStr,
                SearchWithOutTaxTotalMax, SearchTotalFeeMax, SearchFeeFixDateEnd, SearchReceiptStampDateEnd, SearchEntryDateEnd, SearchUpdateDateEnd,
                SearchEntryUser, SearchUpdateUser, SearchEntryPG, SearchUpdatePG, SearchUseFeeBasePtCd,
                SearchWmsStatus, SearchWmsShipDateStr, SearchWmsShipDateEnd, SearchCourseGpCd, SearchCourseCD, SearchCourseCDEda, SearchPitGrp, SearchPit,
                SearchMsItemCd, SearchMsItemName, SearchClItemCd,
                SearchMsCategoryCd, SearchMsCategoryName, SearchMsTildFG, SearchMsTildName,
                SearchMsLot, SearchMsExpDateStr, SearchMsExpDateEnd, SearchMsPackingType,
                AllSearch);
    }
}