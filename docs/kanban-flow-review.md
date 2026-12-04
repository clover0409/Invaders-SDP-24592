# Kanban 流动与质量实践复盘 / Kanban Flow and Quality Review (KAN-21)

> **状态 / Status：最终版本 / Final.** 第 1 节数据截至 2026-12-04 02:00；第 2–4 节的"当前"数字和第 4 节的处理结果截至 2026-12-04 15:20（Asia/Seoul），02:00 的数字单独标注。KAN-19（集成构建与回归）已于 2026-12-04 19:11 完成，其结果和最终的看板数字（截至 2026-12-04 21:10）见第 6 节。
> Section 1 is as of 2026-12-04 02:00. The "current" figures in sections 2–4 and the outcomes in section 4 are as of 2026-12-04 15:20 (Asia/Seoul); 02:00 figures are labelled as such. KAN-19 (integration build and regression) was completed at 2026-12-04 19:11; its results and the final board figures (as of 2026-12-04 21:10) are in section 6.
>
> 来源 / Sources: Jira project KAN (38 work items, status changelog, time-tracking fields, comments) and the pull requests, reviews and comments of `clover0409/Invaders-SDP-24592` (#1–#32).
> 样本很小（32 个 PR、7 名成员、约 11 周），下列数字只描述本项目发生了什么，不能当作因果证明。
> The sample is small (32 PRs, 7 people, about 11 weeks). The numbers describe what happened in this project; they are not causal proof.

## 1. 估算与实际工时 / Estimates and actual effort

| 项目 / Item | 数值 / Value |
| --- | --- |
| 带初始估算的工作项 / Items with an original estimate (in the description) | 25：32 个普通任务中的 24 个 + 1 个子任务（另有 5 个长篇故事，不计）/ 25: 24 of 32 ordinary tasks + 1 subtask (the 5 epics are not counted) |
| 估算合计 / Sum of estimates | 98 active person-hours |
| 填写了 Jira 时间跟踪字段的工作项 / Items with Jira time-tracking fields filled in | **0 of 38** |
| 工作日志 / Work logs | **0** |
| 记录的等待或阻塞时间 / Recorded waiting or blocking time | **0**（没有 Flagged 记录 / no item was ever flagged） |

**缺少数据 / Missing data:** 实际工时、等待时间、阻塞原因都没有记录，所以**无法计算估算偏差**。估算只写在描述正文里，没有填入 Original Estimate 字段。
Actual effort, waiting time and blocker causes were never recorded, so **estimate variance cannot be calculated**. Estimates exist only in description text, not in the Original Estimate field.

## 2. 看板流动 / Board flow

- **计划日期 / Planned targets:** 25 个任务的目标日期在 2026-11-04 到 2026-12-08 之间。截至 12-04，有 24 个已过目标日期，其中 0 个完成；之后截止日期被统一改为 12-06 至 12-08。
  25 tasks had target dates from 2026-11-04 to 2026-12-08. By 12-04, 24 were past their target and none of those was done; due dates were later reset in bulk to 12-06 – 12-08.
- **状态长期不动 / Statuses did not move:** 看板 11-03 建立后，到 11-25 之前没有任何状态变化，而同期 GitHub 上有 PR #14、#15、#16 在开发和评审。Jira 落后于实际工作。
  After the board was set up on 11-03, no status changed until 11-25, while PRs #14, #15 and #16 were being built and reviewed on GitHub. Jira lagged the real work.
- **事后补录 / Recorded after the fact:**
  - KAN-31 于 2026-11-26 16:21 创建，12-03 20:40 前后才移到"完成"（对应 #16）。
    KAN-31 was created on 2026-11-26 at 16:21 and moved to Done only around 12-03 20:40 (for #16).
  - KAN-32–38 于 12-03 20:40 前后由 Mio 的账号补建。KAN-32、33、34 在同一分钟内创建并关闭，对应的工作早已合并：KAN-32 是 10 月合并的 3.1–3.7 基线（#5–#12），KAN-33 是 #14（11-23 合并），KAN-34 是 #15（11-26 合并）。KAN-35–37 对应当时仍在进行的 #20、#18、#19，KAN-38 是新任务。同一时间截止日期也被批量修改。
    KAN-32–38 were created from Mio's account around 12-03 20:40. KAN-32, 33 and 34 were created and closed in the same minute for work that had long merged: KAN-32 is the October 3.1–3.7 baseline (#5–#12), KAN-33 is #14 (merged 11-23) and KAN-34 is #15 (merged 11-26). KAN-35–37 track #20, #18 and #19, then still open; KAN-38 was new work. The bulk due-date change was made at the same time.
- **反复打开 / Reopened:** KAN-3（Done → To Do）、KAN-8（In Progress → Done → To Do，1 分钟内）、KAN-30（To Do → Done → To Do）。看起来是误操作或"完成"标准不清楚。
  KAN-3, KAN-8 (within one minute) and KAN-30 moved to Done and back. These look like misclicks or an unclear definition of done.
- **卡片早于 PR 完成 / Cards closed before their PR merged:** 12-04 有 4 张卡（KAN-15、25、29、30）在对应 PR（#24、#31、#23、#32）合并前就被标为"完成"，同日按"卡片跟随 PR"改回"进行中"；另有 8 张卡的 PR 已合并但卡片仍未关闭，同日改为"完成"。
  On 12-04, four cards (KAN-15, 25, 29, 30) were marked Done before their PRs (#24, #31, #23, #32) merged and were moved back to In Progress the same day; eight cards whose PRs had already merged were still open and were moved to Done.
- **在制品 / Work in progress:** [KAN-1](https://mioyoung0428.atlassian.net/browse/KAN-1)（11-03）已经写明 WIP 政策：每人最多 1 项开发任务，开发中总量 ≤4，审查/测试 ≤3，阻塞的卡仍占在制品。三列看板没有自动限制，政策只靠团队自觉执行。实际遵守情况：
  [KAN-1](https://mioyoung0428.atlassian.net/browse/KAN-1) (11-03) already defines a WIP policy: at most one development task per person, development WIP ≤4, review/testing WIP ≤3, and blocked cards still count. The three-column board does not enforce it automatically; it relies on the team. Adherence:
  - 12-04 02:00：12 个任务 + 1 个长篇故事处于"正在进行"。TANZHAOKUN 3 项、sunchendi86 3 项、WEI JUNJIE 2 项、Mio 2 项，超过每人 1 项；12 项也超过开发 ≤4 与审查/测试 ≤3 的合计 7 项。
    At 02:00: 12 tasks + 1 epic In Progress. TANZHAOKUN 3, sunchendi86 3, WEI JUNJIE 2 and Mio 2, above one per person; 12 also exceeds the combined 7 allowed (development 4 + review/testing 3).
  - 12-04 15:20：8 个任务 + 1 个长篇故事。sunchendi86、WEI JUNJIE、hanjun HE、XU LINHAO 各 2 项，仍超过每人 1 项，总量 8 也超过 7。
    At 15:20: 8 tasks + 1 epic. sunchendi86, WEI JUNJIE, hanjun HE and XU LINHAO have 2 each, still above one per person; the total of 8 also exceeds 7.
  - 看板只有一个"正在进行"列，开发和审查/测试混在一起，因此无法分别检查 ≤4 和 ≤3 两个上限。
    With one In Progress column, development and review/testing are mixed, so the ≤4 and ≤3 limits cannot be checked separately.
- **完成情况 / Done:** 12-04 02:00 时 38 项中 4 项完成、13 项进行中、21 项待办；15:20 为 18 项完成、9 项进行中、11 项待办。
  4 of 38 items were done at 02:00 on 12-04 (13 in progress, 21 to do); at 15:20, 18 done, 9 in progress, 11 to do.

## 3. PR 流动 / Pull request flow

| PR 类型 / Kind | PR | 从创建到合并 / Created → merged | 首次他人反馈 / First non-author feedback |
| --- | --- | --- | --- |
| 文档 / Docs | #1, #2, #4, #13 | 0.1 – 0.5 h | 仅 #4 有（0.3 h）/ only #4 (0.3 h) |
| 3.1–3.7 基线 / Baseline | #5 – #11 | 74 h（同时合并 / merged together） | 41 – 71 h |
| 功能 / Features | #14, #15, #16 | 278 h, 182 h, 158 h | 278 h, 120 h, 144 h |
| 功能 / Features（11-25 – 11-30 开 / opened） | #17, #18, #19, #21, #22 | 215 h, 184 h, 184 h, 85 h, 73 h | 133 h, 124 h, 138 h, 4 h, 73 h |
| 期末冲刺 / Final sprint（12-03 – 12-04 开 / opened） | #25, #29, #31 | 8 h, 1 h, 2 h | 7 h, 1 h, 合并前无 / none before merge |
| 仍开放 / Still open（12-04 15:20） | #20, #23, #24, #26, #27, #28, #32 | — | 1 – 138 h（#20: 138 h；12-03 后开的: 1 – 8 h） |

- 11 月的功能 PR 平均要等 **5 – 6 天** 才收到第一条他人反馈；收到反馈后通常很快就合并或修改。等待评审是周期时间里最长的部分。期末冲刺期间（12-03 起）首次反馈缩短到 **1 – 8 小时**。
  Feature PRs opened in November waited **5 – 6 days** for the first non-author feedback; once feedback arrived, merging or fixing followed quickly. Waiting for review was the longest part of the cycle time. In the final sprint (from 12-03) the first feedback came within **1 – 8 hours**.
- 7 个仍开放的 PR 已连同评审修复一起放进整合 PR #33，等待合并。
  The seven open PRs, with their review fixes, are bundled in integration PR #33, which is awaiting merge.
- #31 在合并前没有收到非作者评审，是第一个这样合并的代码 PR（此前没有评审就合并的 #1–#3、#12、#13 都是文档、同步或回滚）。
  #31 merged without non-author review, the first code PR to do so (the earlier unreviewed merges, #1–#3, #12 and #13, were docs, sync or a revert).
- 没有他人反馈就合并的：#1、#2、#3、#12、#13（文档、同步、回滚）。#2 合并后 24 分钟就被 #3 回滚。所有代码 PR（#5–#11、#14–#16）合并前都至少有一位非作者评审。
  Merged without non-author feedback: #1, #2, #3, #12, #13 (docs, sync, revert). #2 was reverted by #3 24 minutes after merging. Every code PR (#5–#11, #14–#16) had at least one non-author reviewer before merging.

## 4. 评审发现与缺陷 / Review findings and defects

处理结果截至 2026-12-04 15:20。 / Outcomes as of 2026-12-04 15:20.

| 来源 / Where | 发现 / Finding | 类型 / Kind | 结果 / Outcome |
| --- | --- | --- | --- |
| #19 评审 / review (wrxtzk) | 档案读到未知成就 ID 时抛异常，整个档案被当成损坏，违反需求 3.9 / Unknown achievement IDs made the whole profile count as corrupt, against requirement 3.9 | 真实缺陷 / Real defect | 已修复：未知 ID 被保留 / Fixed: unknown IDs are kept (2026-12-04) |
| #20 评审 / review (wrxtzk) | 为通过测试削弱了原有断言 / Existing test assertions were weakened to fit the change | 测试质量 / Test quality | 已修复：恢复原断言，另写装饰测试 / Fixed: original assertions restored, separate cosmetic tests |
| #20 评审 / review | 装备后无法卸下 / Cosmetics could not be unequipped | 体验 / UX | 已修复：机库按 1、2 切换 / Fixed: keys 1 and 2 in the Hangar |
| #18、#19 | 分支里带着已合并 #15 的重复提交，与 main 冲突 / Branches carried duplicate commits of already-merged #15 and conflicted with main | 流程 / Process | 已 rebase / Rebased |
| #16 与 #19 / with #19 | 两个 PR 改了同一个枚举和 `achievement.count` 默认值 / Both changed the same enum and `achievement.count` fallback | 合并协调 / Coordination | 已在 #19 中统一 / Reconciled in #19 |
| #15 | 合并前补了一次修复（生存模式 Esc 残留与截止帧）/ A fix was added before merge (survival Escape carryover and deadline frame) | 合并前发现 / Found before merge | 已合并 / Merged |
| #17 评审 / review (arjen12138) | 加载幽灵文件前没有限制文件大小 / The ghost loader read the whole file before checking its size | 真实缺陷 / Real defect | 已修复 / Fixed (fc17d14) |
| #17 评审 / review (clover0409) | 回放在最后一个采样点就显示结束，早于真实结束时间 / Playback ended at the last sample, before the real run end | 真实缺陷 / Real defect | 已在 #21 中修复 / Fixed in #21 (2d04db8) |
| #17 与 #21 / with #21 | 两个 PR 都新建了 `GhostStore`、`GhostTrack`，#17 合并后 #21 冲突 / Both added `GhostStore` and `GhostTrack`; #21 conflicted after #17 merged | 合并协调 / Coordination | 已解决：保留 #21 的版本 / Resolved by keeping #21's versions (e5bb204) |
| #23 与 #32 评审 / review (MiooYoung) | 两个 PR 各自定义了不兼容的"存档版本 2"分关格式 / Each defined an incompatible "profile version 2" stage layout | 合并协调 / Coordination | 已解决：统一用 #32 的格式 / Resolved: #32's format adopted |
| #23 与 #31 / with #31 (MiooYoung) | 射击和未命中事件共用子弹 ID，去重时未命中被丢弃，命中率会算错 / A shot and its miss share a bullet ID, so misses were dropped as duplicates | 真实缺陷 / Real defect | 合并前修复 / Fixed before merge |
| #32 评审 / review (MiooYoung) | Swing 吞掉 Tab 键，结算界面打不开分关战报；7 关战报超出窗口 / Swing consumed Tab, so the stage report could not open; a 7-stage report overflowed the window | 真实缺陷 / Real defect | 合并前修复 / Fixed before merge |
| #24 评审 / review (clover0409) | 布局测试没有检查成就内容，删掉整个成就列表测试仍通过 / The layout test did not assert achievement content | 测试质量 / Test quality | 已补断言，变异检查通过 / Assertions added; mutation check now fails as expected |
| #20 评审 / review (clover0409) | 按住 1、2 键会反复切换装饰 / Holding 1 or 2 toggled the cosmetic repeatedly | 体验 / UX | 已修复 / Fixed |
| #28 评审 / review (MiooYoung) | 幽灵分数标签与飞船同一行，会遮住飞船 / The ghost label shared the ship's row and covered it | 体验 / UX | 已修复 / Fixed |
| #19 说明 / description | 关机压力测试在 Windows 上偶发超时（80 个快照只写出 75–77 个），在未改动的 #15 上也能复现 / The shutdown stress test intermittently times out on Windows (75–77 of 80 snapshots written), also on unmodified #15 | 不稳定测试 / Flaky test | **未处理，没有工作项 / Open, no work item** |

**缺少数据 / Missing data:** Jira 里没有缺陷类型的工作项，合并后发现的**回归缺陷数量无法统计**。上表只包含 PR 评论里能看到的问题。
There is no bug issue type in Jira, so **regression defects found after merging cannot be counted**. The table lists only what is visible in PR comments.

## 5. 建议 / Recommendations

每条建议都写了依据和适用范围。 / Each recommendation states its evidence and limits.

1. **记录实际工时 / Log actual time.** 依据：38 项中 0 项有工时，估算偏差无法计算（第 1 节）。做法：完成卡片时在 Jira 填 Time spent，并用 Flag 标记阻塞。适用范围：只在团队愿意每次花约 1 分钟填写时有效。
   Evidence: 0 of 38 items have time logged (section 1). Fill in Time spent when closing a card and flag blockers. Only useful if the team spends about a minute per card on it.
2. **PR 和卡片一起移动 / Move the card with the PR.** 依据：看板三周没有变化，而 PR 在推进；完成的卡片是事后补录的（第 2 节）。做法：开 PR 时把卡片移到"进行中"，合并时移到"已完成"，并在 PR 标题里写卡片编号（#21、#22 已经这样做）。
   Evidence: the board did not move for three weeks while PRs progressed, and done cards were recorded afterwards (section 2). Move the card when the PR opens and merges, and put the key in the PR title, as #21 and #22 already do.
3. **评审设定 48 小时目标 / Aim for first review within 48 hours.** 依据：功能 PR 首次反馈要 5–6 天，而 #21 在 4 小时内就得到反馈（第 3 节）。限制：只有 8 个功能 PR，而且期中、考试周可能是主要原因，不一定是流程问题。
   Evidence: feature PRs waited 5–6 days for the first feedback, while #21 got it in 4 hours (section 3). Limit: only 8 feature PRs, and exam weeks may explain much of the delay.
4. **合并后从 main 重新建分支 / Branch from main after a merge.** 依据：#18、#19 带着 #15 的重复提交，产生了冲突（第 4 节）。做法：依赖的 PR 合并后，先 `git rebase` 到最新 `main`，再继续。
   Evidence: #18 and #19 carried duplicate #15 commits and conflicted (section 4). After the PR you depend on merges, rebase onto the latest `main` before continuing.
5. **保留"非作者评审后才合并" / Keep non-author review before merging.** 依据：评审发现了真实缺陷（#19 档案兼容）和被削弱的测试（#20）；唯一未经评审的回滚发生在无评审的 #2 上（第 3、4 节）。限制：样本中评审发现的问题都比较小。
   Evidence: reviews caught a real defect (#19 profile compatibility) and weakened tests (#20); the only revert followed the unreviewed #2 (sections 3, 4). Limit: the issues found were all small.
6. **执行已有的 KAN-1 WIP 政策 / Enforce the existing KAN-1 WIP policy.** 依据：政策写明每人 1 项、开发 ≤4、审查/测试 ≤3，但 02:00 与 15:20 两个时间点都有 4 人超过每人 1 项，总量也超过上限（第 2 节）。做法：把"正在进行"拆成"开发中"和"审查/测试"两列，并在 Jira 看板上设置列上限，使这两个限制可以被看到和检查；不另定新的上限。限制：没有工时数据，无法证明超出 WIP 是延期的原因。
   Evidence: the policy sets one per person, development ≤4 and review/testing ≤3, yet at both 02:00 and 15:20 four people were above one item and the total exceeded the limits (section 2). Split In Progress into Development and Review/Testing columns and set Jira column limits so both limits are visible and checkable; no new limit is proposed. Limit: without effort data we cannot show that exceeding WIP caused the delays.
7. **为不稳定测试开一张卡 / Open a card for the flaky test.** 依据：关机压力测试在 Windows 上偶发失败，目前没有工作项跟踪（第 4 节）。
   Evidence: the shutdown stress test intermittently fails on Windows and no work item tracks it (section 4).

## 6. 集成结果与最终数字 / Integration results and final figures

### 6.1 KAN-19 集成构建与回归 / KAN-19 integration build and regression

结果由 Mio 记录在 KAN-19，本节只做汇总；未重新运行。 / Recorded by Mio on KAN-19 and summarized here; not re-run for this review.

| 检查 / Check | 对象 / Target | 结果 / Result |
| --- | --- | --- |
| 构建 / Build (`scripts/build.ps1`, JDK 21) | 候选版本 / candidate `1f47d4a` + #34 + #35 | 通过，149 个源文件 / Pass, 149 source files |
| `./gradlew check` | 同上 / same | 574 项 JUnit 通过、0 失败、4 项环境相关跳过；Spotless、测试登记检查和独立冒烟套件通过 / 574 passed, 0 failed, 4 environment-dependent skips; Spotless, test-registration check and standalone smoke suites passed |
| 启动 / Launch (isolated save directory) | 同上 / same | 到达标题画面，日志无错误，退出码 0 / Reached the title screen, no log errors, exit code 0 |
| 场景脚本 / Scenario script (real `RecordsService`) | 同上 / same | 23 项全部通过：正常结束、中途退出、成就、重启恢复、档案损坏恢复 / 23 of 23 passed: normal end, mid-run quit, achievements, restart, corrupted-profile recovery |
| 代码与渲染核验 / Code and render checks | 最终 main / final main `917eea4`（与候选版本代码树相同 / same tree as the candidate） | Records 翻页、通知、幽灵与分数差、每关战报、商店与 Hangar、60 秒生存相关测试通过；50 个音频路径都存在 / Records paging, notifications, ghost and score difference, stage report, shop and Hangar, and survival tests pass; all 50 audio paths exist |

**局限 / Limits:** 没有逐项人工试玩（声音是否实际播放、手感需要人确认）；跨组依赖 DEP-1/2/3 没有对接方，只做了本地接线。测试中发现 `RecordsService` 本身按 run ID 去重、不检查局是否已放弃，放弃判定在 `Core`/`InfiniteGameScreen` 中完成，目前游戏路径正确，仅供评审参考。
No item-by-item manual playthrough was done (actual sound and feel need a person), and the cross-team dependencies DEP-1/2/3 had no counterpart, so only local wiring was checked. Testing also noted that `RecordsService` deduplicates by run ID only and does not itself reject abandoned runs; `Core`/`InfiniteGameScreen` enforce that, so the game paths are correct.

### 6.2 最终看板数字 / Final board figures (2026-12-04 21:10)

| 项目 / Item | 02:00 | 15:20（第 2 节 / section 2） | 21:10 |
| --- | --- | --- | --- |
| 已完成 / Done | 4 of 38 | 见第 2 节 / see section 2 | **35 of 38** |
| 未完成 / Open | 34 | — | 3：KAN-7（长篇故事，进行中 / epic, in progress）、KAN-21（本卡 / this card）、KAN-22（展示材料，待办 / presentation, to do） |
| 记录了工时的工作项 / Items with time logged | 0 | — | 3（KAN-11、KAN-12、KAN-27，合计 6.5 h / 6.5 h in total） |

- 12-04 一天内有 35 次移到"已完成"，集中在 13 点（10 次）、16 点（8 次）和 18 点（6 次）。这说明第 2 节"PR 和卡片一起移动"的问题在最后一天被集中补齐，而不是随 PR 同步进行。
  35 moves to Done were recorded on 12-04, bunched at 13:00 (10), 16:00 (8) and 18:00 (6). The board caught up with the PRs in batches on the last day rather than moving with each PR (section 2, recommendation 2).
- 工时只覆盖 3 of 38 项，估算偏差仍然无法计算；建议 1 依然成立。
  Time is logged on only 3 of 38 items, so estimate variance still cannot be calculated; recommendation 1 still applies.
- 截至本次更新，PR 共 35 个（#1–#35）。第 3 节的评审等待时间没有在 21:10 重新统计，仍以 15:20 的数字为准。
  There are now 35 PRs (#1–#35). The review-wait figures in section 3 were not recounted at 21:10 and remain as of 15:20.
- 建议 7 的不稳定测试仍没有工作项；KAN-19 的运行中没有出现失败，但一次通过不能说明问题已经消失。
  The flaky test in recommendation 7 still has no work item. KAN-19's run had no failures, but one clean run does not show the problem is gone.
